# Páginas Amarillas — Ayuntamiento de Boadilla del Monte (Español)

Buscador por consola de los datos de contacto y las personas de referencia
del Ayuntamiento de Boadilla del Monte, en dos implementaciones gemelas.

## Qué contiene

- **77 contactos** (58 servicios y 19 personas) en [`../datos/contactos.csv`](../datos/contactos.csv),
  verificados el 2026-12-10 desde:
  [Contacto](https://ayuntamientoboadilladelmonte.org/contacto) (C/ Juan Carlos I 42,
  91 634 93 00, atencion 010 desde Boadilla) ·
  [Directorio telefónico oficial](https://ayuntamientoboadilladelmonte.org/tu-ciudad/guia-util/telefonos-edificios-administrativos) ·
  [Equipo de Gobierno](https://ayuntamientoboadilladelmonte.org/tu-ayuntamiento/gobierno-municipal/equipo-de-gobierno)
  (Javier Úbeda Liébana, alcalde-presidente, y su equipo).
- Cada fila guarda su URL de origen: si un teléfono cambia, sabes dónde comprobarlo.

## Linux — Java ☕

Requisitos: Java 17 o superior (`java -version`). Sin Maven ni internet.

```bash
cd linux-java
./compilar.sh      # crea buscador.jar con javac
./probar.sh        # pruebas automáticas
./ejecutar.sh --buscar biblioteca
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # interactivo: escribe «biblioteca», «personas», «salir»
```

## Windows — .NET 🪟

Requisitos: SDK de .NET 8 o superior ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar alcalde
publish\BuscadorAytoBoadilla.exe --listar --tipo servicio
```

La versión .NET es multiplataforma (de consola): el mismo código se prueba
en Linux con `../windows-dotnet/probar.sh`, ideal para docencia.

## Opciones (idénticas en Java y .NET)

| Opción | Qué hace |
|---|---|
| `--buscar <texto...>` | Busca en nombre, cargo, teléfono, correo, dirección y notas. Sin acentos ni mayúsculas; con varias palabras exige todas (AND). |
| `--listar [--tipo servicio\|persona]` | Lista todo o solo servicios / solo personas. |
| `--tipo servicio\|persona` | Filtra una búsqueda. |
| `--idioma es\|en\|eu\|ast` | Interfaz en español, inglés, euskera o asturiano (bable). |
| `--datos <ruta.csv>` | Otro CSV. Por defecto encuentra `../datos/contactos.csv`. |
| `--exportar <fichero.csv> [consulta]` | Guarda el resultado como CSV. |
| `--ayuda` | Ayuda. Sin argumentos: modo interactivo. |

Códigos de salida: `0` ok · `1` error de uso/datos · `2` sin resultados.

## Actualizar los datos

Edita solo `datos/contactos.csv` (separador `;`, 10 columnas, ver guía),
ejecuta `python3 herramientas/validar-datos.py` (regenera el JSON) y listo:
ambos programas leen el mismo archivo, sin recompilar.

## Aprender

Sigue la [guía didáctica en español](guia-didactica-es.md): conceptos,
comparación Java↔C#, ejercicios paso a paso y solución de problemas.
Espejo GitHub⇄GitLab: [MIRROR.md](MIRROR.md).
