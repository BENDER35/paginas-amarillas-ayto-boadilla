# Guía didáctica — Páxines Marielles de Boadilla del Monte (asturianu/bable)

> Pa quién ye: pa quien sabe usar un ordenador y quier entender, pasu a
> pasu, cómo funciona un buscador cenciellu escritu en dos llinguaxes
> (Java pa Linux y C#/.NET pa Windows) colos **mesmos datos**. Pa siguir
> los capítulos 1–3 nun precises saber programar.

## 1. El problema, en pallabres llanes

«Preciso'l teléfono de la biblioteca» o «¿quién lleva Sanidad?».
La solución nun ye memorizar 77 contautos: ye guardalos nuna tabla
(una fueya de cálculu o un CSV) y escribir un programa que la lea y
responda entrugues. Eso ye esautu esti proyeutu.

## 2. Los datos: una tabla con 10 columnes

`datos/contactos.csv` ye testu planu, separador `;` (puntu y coma, porque
les direiciones lleven comas). Cada llinia ye un contautu:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
P01;persona;Javier Úbeda Liébana;Alcalde-Presidente;916349311;alcalde@...;...
```

- `tipo` = `servicio` (conceyalía, centru…) o `persona` (alcalde, conceyales).
- La última columna, `fuente`, ye la URL oficial de onde salió'l datu.
  Un datu ensin fonte caduca en silenxu; con fonte, siempre puede
  comprobase.

**Exerciciu 1.** Abri'l CSV con un editor de testu. Cambia un teléfono
ficticiu, guarda, executa'l buscador y comproba que atopa'l cambiu
*sin recompilar res*. Esa ye la ventaya de dixebrar datos y programa.

## 3. La idea del buscador: normalizar

Buscar «ubeda» tien d'atopar «Úbeda». Por eso, enantes de comparar,
ambos programes convierten el testu a minúscules y-y quiten los acentos
(*normalización*):

- Java: `Normalizer` + quitar les marques `\p{Mn}` (ve `Buscador.java`).
- C#: `Normalize(FormD)` + descartar `NonSpacingMark` (ve `Buscador.cs`).

Y la busqueda ye «AND»: si escribes `policia local`, la ficha tien de
contener les dos pallabres.

**Exerciciu 2.** Prueba en dambos programes: `ubeda`, `ÚBEDA`, `UBEDA`
y compara. Depués prueba `xyzzy`: ensin resultaos y códigu de salida 2.

## 4. Mapa del proyeutu (2 programes, 1 tabla)

```
datos/contactos.csv          ← la ÚNICA fonte de datos (77 files)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main        (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas  (C#)
herramientas/                validador y xenerador de JSON (Python)
```

Cada par Java/C# fai lo mesmo cola mesma lóxica, pa aprender a comparar
llinguaxes sobre un casu real:

| Conceutu | Java | C# / .NET |
|---|---|---|
| Ficha inmutable | `record Contacto(...)` | `record Contacto(...)` |
| Quitar acentos | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Lleir llinies UTF-8 | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Puntu d'entrada | `Main.main(String[])` | `Program.Main(string[])` |
| Salir con códigu | `System.exit(n)` | `return n` en `Main` |
| Mou interactivu | `Scanner` | `Console.ReadLine()` |

**Exerciciu 3.** Abri `Buscador.java` y `Buscador.cs` llau a llau y atopa
les dos normalizaciones. Seis llinies en cada llinguaxe: el conceutu ye
el mesmu, camuda la biblioteca.

## 5. Compilar y executar

### Linux (Java)

```bash
cd linux-java && ./compilar.sh      # javac --release 17 + jar (ensin Maven, ensin internet)
./ejecutar.sh --buscar biblioteca   # o direutamente: java -jar buscador.jar --buscar biblioteca
python3 ../herramientas/validar-datos.py   # enantes: valida la tabla
```

El `.jar` busca `contactos.csv` en `datos/`, `../datos/` o con `--datos`.
Tamién hai un `pom.xml` por si prefieres Maven (`mvn package`).

### Windows (.NET)

En PowerShell o CMD, dientro de `windows-dotnet\`:

```bat
probar-windows.bat      REM pruebes automátiques
compilar-windows.bat    REM crea publish\BuscadorAytoBoadilla.exe
ejecutar-windows.bat --buscar alcalde
```

El `.exe` ye de consola, igual que en Linux: vas usar la mesma sintaxis
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
Si solu tienes .NET 10 instaláu, el proyeutu (net8.0 + `RollForward`)
funciona igual; nun Windows «normal» basta'l runtime de .NET 8.

## 6. Les pruebes: la rede de seguridá

`probar-todo.sh` (Linux/macOS) o los `.bat` (Windows) executen la mesma
batería en dambos programes: carga >70 contautos, «ubeda» ensin acentu
atopa a Úbeda, busqueda por teléfono, filtru por tipu, ensin resultaos,
códigos de salida 0/1/2 ya interfaz n'inglés.

**Exerciciu 4.** Rómpe algo a propósitu (borra un campu d'una fila del
CSV) y executa `python3 herramientas/validar-datos.py`: tien de fallar
con un mensaxe que diz la fila y el númberu de campos. Depués arréglalo.
Ese bucle *romper → ver l'error → correxir* ye programar.

**Exerciciu 5.** Añade una persona real publicada na web oficial:
copia la so fila con un id nuevu (`P20`), valida, xenera'l JSON y busca
l'apellíu ensin acentos. Acabes de publicar un datu nuevu… ensin recompilar.

## 7. Idiomes de la interfaz

`--idioma ast` camuda los testos del programa (ayuda, avisos) a asturianu
(bable) (`es|en|eu|ast`). Los nomes propios y los cargos oficiales **nun**
se traducen: «Concejal-delegado de Sanidad» ye'l títulu oficial, y
traducilo crearía un datu falsu. Mira [README.ast.md](README.ast.md).

## 8. Problemes frecuentes (y la so arreglo)

| Síntoma | Causa probable | Arreglo |
|---|---|---|
| `No se encuentra contactos.csv` | Executasti fuera de la carpeta del proyeutu | Executa dende la raíz o `linux-java/`, o pasa `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | Escaecisti un `;` (un campu vacíu tamién precisa'l so `;`) | Cuenta los separadores: el teléfono vacíu de «Ambulancia» lleva **cuatro** `;` siguíos enantes de les notes |
| `â€¦` o rarezes colos acentos | El CSV guardóse n'otru encoding | Guárdalu como **UTF-8**; dambos programes lleen UTF-8 |
| En Windows, «dotnet no se reconoce» | Falta'l SDK | Instala .NET 8 LTS dende https://dotnet.microsoft.com/download |
| «ubeda» nun atopa res | Consulta con carauteres de más, ex. `ubeda,` | Quita la puntuación: la busqueda ye por pallabres sueltes |
| Java: `javac` nun s'atopa | JDK nun instaláu (solu runtime) | `sudo apt install default-jdk` (Debian/Ubuntu) o'l to xestor habitual |

## 9. Pa siguir aprendiendo

1. Exporta (`--exportar resultado.csv`) y abri'l resultáu nuna fueya de cálculu.
2. Añade una opción `--campo telefono` que busque solu nel teléfono.
3. Convierte'l mou interactivu nuna ventanina gráfica (Swing en Java,
   WPF/WinForms en .NET) reutilizando `Buscador` tal cual.
4. Publica los tos cambios nes dos «copies» remotes: mira [MIRROR.md](MIRROR.md).

*Datos oficiales verificaos el 2026-12-10 en ayuntamientoboadilladelmonte.org.
Proyeutu independiente, ensin afiliación col conceyu.*
