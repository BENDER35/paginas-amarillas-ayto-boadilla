# Teaching guide — Boadilla del Monte Yellow Pages

> Who this is for: anyone who can use a computer and wants to understand,
> step by step, how a simple search program works in two languages
> (Java for Linux and C#/.NET for Windows) sharing **the same data**.
> You don't need to know programming for chapters 1–3.

## 1. The problem, in plain words

"I need the library's phone number" or "who is in charge of Health?".
The answer is not memorising 77 contacts: it's storing them in a table
(a spreadsheet or CSV file) and writing a program that reads it and
answers questions. That is exactly this project.

## 2. The data: a 10-column table

`datos/contactos.csv` is plain text with `;` (semicolon) separators
— semicolons because addresses contain commas. Each line is one contact:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
P01;persona;Javier Úbeda Liébana;Alcalde-Presidente;916349311;alcalde@...;...
```

- `tipo` = `servicio` (department, centre…) or `persona` (mayor, councillors).
- The last column, `fuente` (source), is the official URL each datum came
  from. A datum without a source silently expires; with one, you can always
  re-check it.

**Exercise 1.** Open the CSV in a text editor. Change one phone number,
save, run the search and confirm it finds your change *without recompiling
anything*. That is the point of separating data from program.

## 3. The search idea: normalise

Searching "ubeda" must find "Úbeda". So before comparing, both programs
lowercase the text and strip accents (*normalisation*):

- Java: `Normalizer` + removing `\p{Mn}` marks (see `Buscador.java`).
- C#: `Normalize(FormD)` + dropping `NonSpacingMark` (see `Buscador.cs`).

Search is "AND": `policia local` requires both words in the record.

**Exercise 2.** In both programs try `ubeda`, `ÚBEDA`, `UBEDA` and compare.
Then try `xyzzy`: no results, exit code 2.

## 4. Project map (2 programs, 1 table)

```
datos/contactos.csv          ← the ONLY data source (77 rows)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main        (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas  (C#)
herramientas/                validator and JSON generator (Python)
```

Each Java/C# pair does the same thing with the same logic, so you can
compare languages on a real case:

| Concept | Java | C# / .NET |
|---|---|---|
| Immutable record | `record Contacto(...)` | `record Contacto(...)` |
| Strip accents | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Read UTF-8 lines | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Entry point | `Main.main(String[])` | `Program.Main(string[])` |
| Exit with a code | `System.exit(n)` | `return n` from `Main` |
| Interactive input | `Scanner` | `Console.ReadLine()` |

**Exercise 3.** Open `Buscador.java` and `Buscador.cs` side by side and
find the two normalisations. Six lines each: same concept, different library.

## 5. Build and run

### Linux (Java)

```bash
cd linux-java && ./compilar.sh      # javac --release 17 + jar (no Maven, no internet)
./ejecutar.sh --buscar biblioteca   # or: java -jar buscador.jar --buscar biblioteca
python3 ../herramientas/validar-datos.py   # validate the table first
```

The `.jar` looks for `contactos.csv` in `datos/`, `../datos/`, or via
`--datos`. A `pom.xml` is included if you prefer Maven (`mvn package`).

### Windows (.NET)

In PowerShell or CMD, inside `windows-dotnet\`:

```bat
probar-windows.bat      REM automated tests
compilar-windows.bat    REM creates publish\BuscadorAytoBoadilla.exe
ejecutar-windows.bat --buscar alcalde
```

The `.exe` is a console program, just like on Linux: same syntax
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
If you only have .NET 10 installed, the project (net8.0 + `RollForward`)
still runs; on a normal Windows machine the .NET 8 runtime is enough.

## 6. Tests: your safety net

`probar-todo.sh` (Linux/macOS) or the `.bat` files (Windows) run the same
suite on both programs: >70 contacts load, accent-less "ubeda" finds
Úbeda, search by phone, filter by type, no-results case, exit codes
0/1/2, and English UI.

**Exercise 4.** Break something on purpose (delete one field from a CSV
row) and run `python3 herramientas/validar-datos.py`: it must fail naming
the row and the field count. Then fix it.
That *break → read the error → fix* loop is programming.

**Exercise 5.** Add a real person published on the official website:
copy a row with a new id (`P20`), validate, regenerate the JSON and search
their surname without accents. You just published a new datum… with no recompile.

## 7. Interface languages

`--idioma en` switches the program's texts (help, messages) to English,
Basque (`eu`) or Asturian/bable (`ast`). Proper names and official titles
are **not** translated: "Concejal-delegado de Sanidad" is the official
title, and translating it would create a false datum. See
[README.eu.md](README.eu.md) / [README.ast.md](README.ast.md).

## 8. Common problems (and fixes)

| Symptom | Likely cause | Fix |
|---|---|---|
| `No se encuentra contactos.csv` | You ran it outside the project folder | Run from the repo root or `linux-java/`, or pass `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | A missing `;` (empty fields still need their `;`) | Count separators: an empty phone needs **four** `;` in a row before the notes |
| `â€¦` or weird accents | CSV saved in another encoding | Save as **UTF-8**; both programs read UTF-8 |
| Windows: "dotnet not recognized" | SDK missing | Install .NET 8 LTS from https://dotnet.microsoft.com/download |
| "ubeda" finds nothing | Extra characters, e.g. `ubeda,` | Drop punctuation: search is by separate words |
| Java: `javac` not found | JDK not installed (runtime only) | `sudo apt install default-jdk` (Debian/Ubuntu) or your usual package manager |

## 9. Keep learning

1. Export (`--exportar resultado.csv`) and open the result in a spreadsheet.
2. Add a `--campo telefono` option that searches only the phone field.
3. Turn interactive mode into a small window (Swing in Java,
   WPF/WinForms in .NET) reusing `Buscador` as-is.
4. Publish changes to both remotes: see [MIRROR.md](MIRROR.md).

*Official data verified 2026-12-10 at ayuntamientoboadilladelmonte.org.
Independent project, not affiliated with the town hall.*
