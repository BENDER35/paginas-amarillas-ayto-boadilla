# Espejo bidireccional GitHub ⇄ GitLab

## Qué se montó

| Dirección | Mecanismo | Dónde vive la configuración |
|---|---|---|
| **GitHub → GitLab** | GitHub Actions empuja ramas y etiquetas al instante (push). El *pull mirror* nativo se intentó configurar por API el 2026-12-10 pero no quedó activo en el plan gratuito (`import_url` seguía vacío), así que el push de Actions es el mecanismo efectivo | [`.github/workflows/mirror-a-gitlab.yml`](../.github/workflows/mirror-a-gitlab.yml) |
| **GitLab → GitHub** | 1) Trabajo de GitLab CI *mirror-a-github* 2) **Sondeo cada 10 min** desde GitHub Actions (respaldo necesario: el 2026-12-10 los pipelines de GitLab fallaron con `ci_quota_exceeded`, sin cuota de CI). El sondeo no consume cuota de GitLab: solo hace `fetch` al repo público y empuja a GitHub si GitLab va por delante | [`.gitlab-ci.yml`](../.gitlab-ci.yml) y [`.github/workflows/mirror-desde-gitlab.yml`](../.github/workflows/mirror-desde-gitlab.yml) |

GitLab solo permite **un** pull-mirror por proyecto, es feature de planes
superiores, y no hace «pull + push» bidireccional nativo: por eso ambas
direcciones se implementan con CI. El resultado práctico es el mismo: un
commit en un lado aparece automáticamente en el otro (en GitLab→GitHub,
como máximo en ~10 minutos por el sondeo, o al instante si GitLab CI tiene cuota).

## Por qué no entra en bucle

Un commit se espeja de una dirección a la otra **una sola vez**. Cuando el
destino recibe el commit y su CI lo devuelve, el push responde
`Everything up-to-date` (el destino ya tiene esos SHA): no hay commits
nuevos, no se dispara nada y la cadena termina. No se usan `push --mirror`
ni `--force`: solo se empujan ramas/etiquetas en el sentido rápido (fast-forward).

> Regla de convivencia: evita editar *el mismo commit* en ambos lados a la
> vez (historiales divergentes). En caso de divergencia, el push de CI
> fallará ruidosamente (non-fast-forward): resuélvelo a mano con un merge
> en tu clon local y vuelve a empujar a un solo lado.

## Secretos necesarios (ya configurados al publicar v1.0.0)

| Plataforma | Nombre | Scope mínimo | Cómo se creó |
|---|---|---|---|
| GitHub | `GITLAB_MIRROR_TOKEN` | GitLab: `write_repository` (+ `api` para el pull mirror si el repo fuera privado) | Token personal de GitLab → `gh secret set GITLAB_MIRROR_TOKEN` |
| GitLab | `GH_MIRROR_TOKEN` (variable de CI, enmascarada) | GitHub: `repo` | Token de GitHub (`gh auth token`) → variable de CI del proyecto |

Los tokens **nunca** van en el repositorio: solo en los ajustes secretos de
cada plataforma. Si revocas un token, el trabajo de espejo avisa
(«Falta el secreto…») y se omite sin romper el resto del CI.

## Cómo verificarlo (lo que se hizo al publicar)

1. `gh repo view` y API de GitLab muestran el mismo HEAD.
2. Commit de prueba en GitHub → el Action de espejo lo empuja a GitLab en
   segundos/minutos y el `git ls-remote` de ambos coincide.
3. Commit de prueba en GitLab → el sondeo programado (o `gh workflow run
   mirror-desde-gitlab.yml`) lo empuja a GitHub y el mismo SHA aparece allí.
   (Si GitLab CI tiene cuota, su propio job lo haría al instante; al
   publicar v1.0.0 la cuota estaba agotada, de ahí el sondeo.)
4. Commit de reversión en un lado para dejar el árbol limpio (también se espeja).

### Resultado de la verificación del 2026-12-10 (v1.0.x)

- **GitHub → GitLab ✅**: varios pushes a GitHub llegaron a GitLab en
  segundos vía `mirror-a-gitlab` (ambos `main` con el mismo SHA).
- **GitLab → GitHub ✅** (tras dos arreglos reales):
  1. El primer sondeo falló con `403 Permission denied to github-actions[bot]`
     al empujar a `main` → se añadió `permissions: contents: write` al
     workflow y se fusionó el commit de prueba creado en GitLab.
  2. Un commit posterior creado **directamente en GitLab** (borrar
     `PRUEBA-ESPEJO.md`) fue empujado a GitHub por el sondeo en ~10 s:
     `git ls-remote` de ambos repos dio el mismo SHA y el fichero ya no
     existía en GitHub.
  3. Además se serializaron los runs del espejo: main + etiqueta a la vez
     empujaban las etiquetas dos veces y GitLab rechazaba la segunda.
- GitLab CI quedó en `failed/ci_quota_exceeded` (sin cuota gratuita), por
  eso el sondeo desde GitHub Actions es la vía efectiva GitLab→GitHub.

## Renovación de los secretos

```bash
# GitHub ← token de tu sesión de glab (funciona como oauth2 para push)
printf %s "$(glab config get token --host gitlab.com)" | gh secret set GITLAB_MIRROR_TOKEN
# GitLab ← token de gh
glab api "projects/<ID_DEL_PROYECTO>" # (ver el id en la URL del proyecto)
glab api "projects/<ID>/variables" -X POST -f key=GH_MIRROR_TOKEN \
  -f value="$(gh auth token)" -F masked=true -F protected=false
```

> Nota (2026-12-10): GitLab respondió `403 Forbidden` al intentar crear un
> PAT nuevo con el token de glab, y el pull-mirror por API no se activó en el
> plan gratuito. Por eso el secreto guardado es el token OAuth de la sesión
> de glab (verificado: autentica para `git push`), renovable con el comando
> de arriba cuando caduque.

## Si algún día deja de funcionar

1. Mira el trabajo fallido (Actions en GitHub / Pipelines en GitLab).
2. Causa típica nº1: token caducado/revocado → genera uno nuevo y vuelve
   a guardarlo con los comandos de arriba.
3. Causa típica nº2: push non-fast-forward por divergencia → merge local.
4. Comprobación rápida:
   `git ls-remote https://github.com/BENDER35/paginas-amarillas-ayto-boadilla.git refs/heads/main`
   debe dar el mismo SHA que en GitLab.
