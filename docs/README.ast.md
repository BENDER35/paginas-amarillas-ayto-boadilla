# Páxines Marielles — Conceyu de Boadilla del Monte (Asturianu / Bable)

Buscador per consola de los datos de contautu y les persones de referencia
del Conceyu de Boadilla del Monte (Madrid), en dos implementaciones ximielgues.

## Qué contién

- **77 contautos** (58 servicios y 19 persones) en [`../datos/contactos.csv`](../datos/contactos.csv),
  verificaos el 2026-12-10 dende:
  [Contautu](https://ayuntamientoboadilladelmonte.org/contacto) (C/ Juan Carlos I 42,
  916349300, dende Boadilla 010) ·
  [Direutoriu telefónicu oficial](https://ayuntamientoboadilladelmonte.org/tu-ciudad/guia-util/telefonos-edificios-administrativos) ·
  [Equipu de gobiernu](https://ayuntamientoboadilladelmonte.org/tu-ayuntamiento/gobierno-municipal/equipo-de-gobierno)
  (Javier Úbeda Liébana, alcalde-presidente, y el so equipu).
- Cada fila guarda la so URL d'orixe: si un teléfono cambia, sabes onde
  comprobalu.

## Linux — Java ☕

Precisa Java 17 o superior (`java -version`). Ensin Maven nin internet.

```bash
cd linux-java
./compilar.sh      # crea buscador.jar con javac
./probar.sh        # pruebes automátiques
./ejecutar.sh --buscar biblioteca
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # mou interactivu: «biblioteca», «personas», «salir»
```

## Windows — .NET 🪟

Precisa'l SDK de .NET 8 o superior ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar alcalde
publish\BuscadorAytoBoadilla.exe --listar --tipo servicio
```

La versión .NET ye multiplataforma (de consola): el mesmu códigu pruébose
tamién en Linux con `../windows-dotnet/probar.sh`, ideal pa la docencia.

## Opciones (idéntiques en Java y .NET)

| Opción | Qué fai |
|---|---|
| `--buscar <testu...>` | Busca en nome, cargu, teléfono, corréu, direición y notes. Ensin acentos nin mayúscules; con delles pallabres esixe toes (AND). |
| `--listar [--tipo servicio\|persona]` | Llista too o solu servicios / persones. |
| `--tipo servicio\|persona` | Filtra una busqueda. |
| `--idioma es\|en\|eu\|ast` | Interfaz n'español, inglés, euskera o asturianu (bable). |
| `--datos <ruta.csv>` | Otru CSV. Por defeutu atopa `../datos/contactos.csv`. |
| `--exportar <ficheru.csv> [consulta]` | Guarda'l resultáu como CSV. |
| `--ayuda` | Ayuda. Ensin argumentos: mou interactivu. |

Códigos de salida: `0` bien · `1` error d'usu/datos · `2` ensin resultaos.

## Actualizar los datos

Edita solu `datos/contactos.csv` (separador `;`, 10 columnes; ve la guía),
executa `python3 herramientas/validar-datos.py` (rexenera'l JSON) y llistu:
ambos programes lleen el mesmu ficheru, ensin recompilar.

## Aprender

Sigue la [guía didáctica n'asturianu](guia-didactica-ast.md): conceutos,
comparanza Java↔C#, exercicios pasu a pasu y solución de problemes.
Espeyu GitHub⇄GitLab: [MIRROR.md](MIRROR.md).
