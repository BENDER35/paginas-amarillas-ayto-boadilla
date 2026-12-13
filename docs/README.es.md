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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.
