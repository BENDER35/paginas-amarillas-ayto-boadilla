# Espejo bidireccional GitHub ⇄ GitLab

## Qué se montó

| Dirección | Mecanismo | Dónde vive la configuración |
|---|---|---|
| **GitHub → GitLab** | 1) *Pull mirror* nativo de GitLab (proyecto → Settings → Repository → Mirroring, `mirror=true`, URL del repo público de GitHub) 2) GitHub Actions empuja ramas y etiquetas | GitLab (pull mirror) y [`.github/workflows/mirror-a-gitlab.yml`](../.github/workflows/mirror-a-gitlab.yml) |
| **GitLab → GitHub** | Trabajo de GitLab CI *mirror-a-github* que empuja ramas y etiquetas a GitHub | [`.gitlab-ci.yml`](../.gitlab-ci.yml) |

GitLab solo permite **un** pull-mirror por proyecto y no hace «pull + push»
bidireccional nativo: por eso la segunda dirección se implementa con CI en
ambos lados. El resultado práctico es el mismo: un commit en un lado
aparece automáticamente en el otro.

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
| GitLab | `GH_MIRROR_TOKEN` (variable de CI, enmascarada) | GitHub: `repo` | Token de GitHub → variable de CI del proyecto |

Los tokens **nunca** van en el repositorio: solo en los ajustes secretos de
cada plataforma. Si revocas un token, el trabajo de espejo avisa
(«Falta el secreto…») y se omite sin romper el resto del CI.

## Cómo verificarlo (lo que se hizo al publicar)

1. `gh repo view` y API de GitLab muestran el mismo HEAD.
2. Commit de prueba en GitHub → en minutos está en GitLab (pull mirror /
   Actions) y el `git ls-remote` de ambos coincide.
3. Commit de prueba en GitLab → CI de GitLab lo empuja a GitHub y el mismo
   SHA aparece en GitHub.
4. Commit de reversión en un lado para dejar el árbol limpio (también se espeja).

## Si algún día deja de funcionar

1. Mira el trabajo fallido (Actions en GitHub / Pipelines en GitLab).
2. Causa típica nº1: token caducado/revocado → genera uno nuevo y vuelve
   a guardarlo con los comandos de arriba.
3. Causa típica nº2: push non-fast-forward por divergencia → merge local.
4. Comprobación rápida:
   `git ls-remote https://github.com/BENDER35/paginas-amarillas-ayto-boadilla.git refs/heads/main`
   debe dar el mismo SHA que en GitLab.
