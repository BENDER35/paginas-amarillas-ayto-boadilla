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
