# Guía didáctica — Páginas Amarillas de Boadilla del Monte

> Para quién es: quien sabe usar un ordenador y quiere entender, paso a paso,
> cómo funciona un programa buscador sencillo escrito en dos lenguajes
> (Java para Linux y C#/.NET para Windows) con los **mismos datos**.
> No necesitas saber programar para seguir los capítulos 1–3.

## 1. El problema, en lenguaje llano

«Necesito el teléfono de la biblioteca» o «¿quién lleva Sanidad?».
La solución no es memorizar 77 contactos: es guardarlos en una tabla
(una hoja de cálculo o un CSV) y escribir un programa que la lea y
responda preguntas. Eso es exactamente este proyecto.

## 2. Los datos: una tabla con 10 columnas

`datos/contactos.csv` es texto plano, separador `;` (punto y coma, porque
las direcciones llevan comas). Cada línea es un contacto:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
P01;persona;Javier Úbeda Liébana;Alcalde-Presidente;916349311;alcalde@...;...
```

- `tipo` = `servicio` (concejalía, centro…) o `persona` (alcalde, concejales).
- La última columna, `fuente`, es la URL oficial de donde salió el dato.
  Un dato sin fuente caduca en silencio; con fuente, siempre se puede comprobar.

**Ejercicio 1.** Abre el CSV con un editor de texto. Cambia un teléfono
ficticio, guarda, ejecuta el buscador y comprueba que encuentra el cambio
* sin recompilar nada *. Esa es la ventaja de separar datos y programa.

## 3. La idea del buscador: normalizar

Buscar «ubeda» debe encontrar «Úbeda». Por eso, antes de comparar,
ambos programas convierten el texto a minúsculas y le quitan los acentos
(*normalización*):

- Java: `Normalizer` + quitar las marcas `\p{Mn}` (ver `Buscador.java`).
- C#: `Normalize(FormD)` + descartar `NonSpacingMark` (ver `Buscador.cs`).

Y la búsqueda es «AND»: si escribes `policia local`, la ficha debe contener
las dos palabras. Con una palabra basta en la mayoría de los casos.

**Ejercicio 2.** Prueba en ambos programas: `ubeda`, `ÚBEDA`, `UBEDA`
y compara. Luego prueba `xyzzy`: ningún resultado y código de salida 2.

## 4. Mapa del proyecto (2 programas, 1 tabla)

```
datos/contactos.csv          ← la ÚNICA fuente de datos (77 filas)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main  (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas (C#)
herramientas/                validador y generador de JSON (Python)
```

Cada par Java/C# hace lo mismo con la misma lógica, para aprender a
comparar lenguajes sobre un caso real. Tabla de equivalencias:

| Concepto | Java | C# / .NET |
|---|---|---|
| Ficha inmutable | `record Contacto(...)` | `record Contacto(...)` |
| Quitar acentos | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| Leer líneas UTF-8 | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Punto de entrada | `Main.main(String[])` | `Program.Main(string[])` |
| Salir con código | `System.exit(n)` | `return n` en `Main` |
| Modo interactivo | `Scanner` | `Console.ReadLine()` |

**Ejercicio 3.** Abre `Buscador.java` y `Buscador.cs` lado a lado.
Subraya mentalmente dónde están las dos normalizaciones. Son 6 líneas en
cada lenguaje: el concepto es el mismo, cambia la biblioteca.

## 5. Compilar y ejecutar

### Linux (Java)

```bash
cd linux-java && ./compilar.sh      # javac --release 17 + jar  (sin Maven, sin internet)
./ejecutar.sh --buscar biblioteca   # o directamente: java -jar buscador.jar --buscar biblioteca
python3 ../herramientas/validar-datos.py   # antes: valida la tabla
```

El `.jar` busca `contactos.csv` en `datos/`, `../datos/` o con `--datos`.
También existe `pom.xml` por si prefieres Maven (`mvn package`).

### Windows (.NET)

En PowerShell o CMD, dentro de `windows-dotnet\`:

```bat
probar-windows.bat      REM pruebas automáticas
compilar-windows.bat    REM crea publish\BuscadorAytoBoadilla.exe
ejecutar-windows.bat --buscar alcalde
```

El `.exe` es de consola, igual que en Linux: usarás la misma sintaxis
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
Si solo tienes .NET 10 instalado, el proyecto (net8.0 + `RollForward`)
funciona igualmente; en un Windows «normal» basta el runtime de .NET 8.

## 6. Las pruebas: la red de seguridad

`probar-todo.sh` (Linux/macOS) o los `.bat` (Windows) ejecutan la misma
batería en ambos programas: carga >70 contactos, «ubeda» sin acento
encuentra a Úbeda, búsqueda por teléfono, filtro por tipo, sin resultados,
códigos de salida 0/1/2, e interfaces en inglés.

**Ejercicio 4.** Rompe algo a propósito (borra un campo de una fila del
CSV) y ejecuta `python3 herramientas/validar-datos.py`: debe fallar con
un mensaje que dice la fila y el número de campos. Después arréglalo.
Ese bucle *romper → ver el error → corregir* es programar.

**Ejercicio 5.** Añade una persona real publicada en la web oficial:
copia su fila con un id nuevo (`P20`), valida, genera el JSON y busca
su apellido sin acentos. Acabas de publicar un dato nuevo… sin recompilar.

## 7. Idiomas de la interfaz

`--idioma en` cambia los textos del programa (ayuda, avisos) a inglés,
euskera (`eu`) o asturiano/bable (`ast`). Los nombres propios y los cargos
oficiales **no** se traducen: «Concejal-delegado de Sanidad» es el título
oficial, y traducirlo crearía un dato falso. Lee [README.eu.md](README.eu.md)
o [README.ast.md](README.ast.md) para ver la documentación en esos idiomas.

## 8. Problemas frecuentes (y su arreglo)

| Síntoma | Causa probable | Arreglo |
|---|---|---|
| `No se encuentra contactos.csv` | Ejecutaste fuera de la carpeta del proyecto | Ejecuta desde la raíz o `linux-java/`, o pasa `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | Olvidaste un `;` (un campo vacío también necesita su `;`) | Cuenta los separadores: el teléfono vacío de «Ambulancia» lleva **cuatro** `;` seguidos antes de las notas |
| `â€¦` o rarezas con acentos | El CSV se guardó en otro encoding | Guárdalo como **UTF-8**; ambos programas leen UTF-8 |
| En Windows, «dotnet no se reconoce» | Falta el SDK | Instala .NET 8 LTS desde https://dotnet.microsoft.com/download |
| «ubeda» no encuentra nada | Consulta con caracteres de más, p. ej. `ubeda,` | Quita la puntuación: la búsqueda es por palabras sueltas |
| Java: `javac` no encontrado | JDK no instalado (solo runtime) | `sudo apt install default-jdk` (Debian/Ubuntu) o tu gestor habitual |

## 9. Para seguir aprendiendo

1. Exporta (`--exportar resultado.csv`) y abre el resultado en una hoja de cálculo.
2. Añade una opción `--campo telefono` que busque solo en el teléfono.
3. Convierte el modo interactivo en una ventanita gráfica (Swing en Java,
   WPF/WinForms en .NET) reutilizando `Buscador` tal cual.
4. Publica tus cambios en las dos «copias» remotas: mira [MIRROR.md](MIRROR.md).

*Datos oficiales verificados el 2026-12-10 en ayuntamientoboadilladelmonte.org.
Proyecto independiente, sin afiliación con el ayuntamiento.*
