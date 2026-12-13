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

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
