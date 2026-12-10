# Yellow Pages — Boadilla del Monte Town Hall (English)

Command-line search for the contact details and people of reference of the
Boadilla del Monte Town Hall (Madrid), in two twin implementations.

## What's inside

- **77 contacts** (58 services and 19 people) in [`../datos/contactos.csv`](../datos/contactos.csv),
  verified on 2026-12-10 from:
  [Contact](https://ayuntamientoboadilladelmonte.org/contacto) (C/ Juan Carlos I 42,
  +34 916349300, local short number 010) ·
  [Official phone directory](https://ayuntamientoboadilladelmonte.org/tu-ciudad/guia-util/telefonos-edificios-administrativos) ·
  [Government team](https://ayuntamientoboadilladelmonte.org/tu-ayuntamiento/gobierno-municipal/equipo-de-gobierno)
  (Mayor Javier Úbeda Liébana and his team).
- Every row keeps its source URL, so you can always re-check a phone number.

## Linux — Java ☕

Needs Java 17 or newer (`java -version`). No Maven, no internet needed.

```bash
cd linux-java
./compilar.sh      # builds buscador.jar with javac
./probar.sh        # automated tests
./ejecutar.sh --buscar biblioteca
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interactive: try «biblioteca», «personas», «salir»
```

## Windows — .NET 🪟

Needs the .NET 8 SDK or newer ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar alcalde
publish\BuscadorAytoBoadilla.exe --listar --tipo servicio
```

The .NET version is cross-platform (console): the same code is tested on
Linux with `../windows-dotnet/probar.sh` — handy for teaching.

## Options (identical in Java and .NET)

| Option | What it does |
|---|---|
| `--buscar <text...>` | Searches name, role, phone, email, address and notes. Accent- and case-insensitive; several words must all match (AND). |
| `--listar [--tipo servicio\|persona]` | Lists everything, or only services / only people. |
| `--tipo servicio\|persona` | Filters a search. |
| `--idioma es\|en\|eu\|ast` | UI in Spanish, English, Basque or Asturian (bable). |
| `--datos <csv path>` | Use another CSV. By default it finds `../datos/contactos.csv`. |
| `--exportar <csv file> [query]` | Saves the result as CSV. |
| `--ayuda` | Help. No arguments: interactive mode. |

Exit codes: `0` ok · `1` usage/data error · `2` no results.

## Updating the data

Edit only `datos/contactos.csv` (`;` separator, 10 columns — see the guide),
run `python3 herramientas/validar-datos.py` (regenerates the JSON), done:
both programs read the same file, no recompile needed.

## Learning

Follow the [teaching guide in English](guia-didactica-en.md): concepts,
Java↔C# comparison, step-by-step exercises and troubleshooting.
GitHub⇄GitLab mirror: [MIRROR.md](MIRROR.md).
