# 📒 Páginas Amarillas — Ayuntamiento de Boadilla del Monte

Buscador de **datos de contacto** y **personas de referencia** del
Ayuntamiento de Boadilla del Monte (Madrid), con dos versiones equivalentes:

| Plataforma | Tecnología | Carpeta | Ejecutable |
|---|---|---|---|
| 🐧 **Linux** | ☕ Java 17+ (sin dependencias) | [`linux-java/`](linux-java/) | `buscador.jar` |
| 🪟 **Windows** | .NET 8 (C#) | [`windows-dotnet/`](windows-dotnet/) | `BuscadorAytoBoadilla.exe` (.NET es multiplataforma: la misma versión se prueba también en Linux/macOS) |

77 contactos verificados el **2026-12-10** desde las páginas oficiales
([Contacto](https://ayuntamientoboadilladelmonte.org/contacto) ·
[Directorio telefónico](https://ayuntamientoboadilladelmonte.org/tu-ciudad/guia-util/telefonos-edificios-administrativos) ·
[Equipo de gobierno](https://ayuntamientoboadilladelmonte.org/tu-ayuntamiento/gobierno-municipal/equipo-de-gobierno)):
58 servicios/concejalías y 19 personas (alcalde, tenientes de alcalde, concejales y jefa de prensa).

> ⚠️ Comprueba siempre el dato en la web oficial antes de usarlo: los cargos
> y teléfonos cambian. Cada fila de [`datos/contactos.csv`](datos/contactos.csv) lleva su URL de origen.

## 🌍 Documentación por idioma / Documentation by language

| Idioma | README | Guía didáctica |
|---|---|---|
| 🇪🇸 Español | [docs/README.es.md](docs/README.es.md) | [docs/guia-didactica-es.md](docs/guia-didactica-es.md) |
| 🇬🇧 English | [docs/README.en.md](docs/README.en.md) | [docs/guia-didactica-en.md](docs/guia-didactica-en.md) |
| 🇪🇸 Euskara | [docs/README.eu.md](docs/README.eu.md) | [docs/guia-didactica-eu.md](docs/guia-didactica-eu.md) |
| 🟦 Asturianu / Bable | [docs/README.ast.md](docs/README.ast.md) | [docs/guia-didactica-ast.md](docs/guia-didactica-ast.md) |

La interfaz de ambos programas también habla los cuatro idiomas:
`--idioma es|en|eu|ast` (los datos —nombres propios y cargos oficiales— quedan en castellano).

## ⚡ Uso rápido (30 segundos)

```bash
# Linux / Java — compilar y probar (no necesita internet ni Maven)
cd linux-java && ./compilar.sh
java -jar buscador.jar --buscar biblioteca
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar                  # modo interactivo

# Windows / .NET — en PowerShell o CMD, dentro de windows-dotnet\
compilar-windows.bat                     # o: dotnet publish -c Release
publish\BuscadorAytoBoadilla.exe --buscar alcalde
```

Búsqueda sin acentos ni mayúsculas: `ubeda`, `UBEDA` y `Úbeda` encuentran lo mismo.
Ejemplos: `--buscar policia local`, `--buscar 916349300`, `--buscar cultura --tipo servicio`.

## ✅ Pruebas

```bash
./probar-todo.sh        # datos + Java + .NET (en Windows: los .bat de windows-dotnet\)
```

## 🔄 Código espejo (GitHub ⇄ GitLab)

Repositorio principal en **GitHub** y espejo automático **bidireccional** en **GitLab**
(ensayo GitLab→GitHub vía CI de GitLab y GitHub→GitLab vía GitHub Actions + *pull mirror*).
Arquitectura, secretos necesarios y cómo se verifica: [docs/MIRROR.md](docs/MIRROR.md).

## 📦 Versión lista para descargar

Cada etiqueta `v*}*` publica un ZIP en GitHub Releases con el `.jar` de Java,
el `.exe` de Windows, los datos y la documentación en los cuatro idiomas.
Sin etiqueta también puedes descargar el proyecto con *Code → Download ZIP*.

## 📄 Licencia

MIT — úsalo, cópialo y modifícalo libremente. Las denominaciones oficiales
pertenecen al Ayuntamiento de Boadilla del Monte; este proyecto no está
afiliado al ayuntamiento.

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
