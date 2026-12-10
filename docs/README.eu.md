# Orri Horiak — Boadillako Mendearen Udaletxea (Euskara)

Boadilla del Monteko Udaletxearen (Madril) harremanetarako datuak eta
erreferentziazko pertsonak kontsola bidez bilatzeko tresna, bi
inplementazio biki-zatitan.

## Edukia

- **77 kontaktu** (58 zerbitzu eta 19 pertsona) [`../datos/contactos.csv`](../datos/contactos.csv)
  fitxategian, 2026-12-10ean egiaztatuak iturri hauetatik:
  [Harremana](https://ayuntamientoboadilladelmonte.org/contacto) (Juan Carlos I kalea, 42,
  916349300, Boadillatik 010) ·
  [Telefono direktorio ofiziala](https://ayuntamientoboadilladelmonte.org/tu-ciudad/guia-util/telefonos-edificios-administrativos) ·
  [Gobernu taldea](https://ayuntamientoboadilladelmonte.org/tu-ayuntamiento/gobierno-municipal/equipo-de-gobierno)
  (Javier Úbeda Liébana alkatea eta haren taldea).
- Errenkada bakoitzak jatorrizko URL-a gordetzen du: telefono bat aldatzen
  bada, badakizu non egiaztatu.

## Linux — Java ☕

Java 17 edo berriagoa behar du (`java -version`). Mavenik eta internetik gabe.

```bash
cd linux-java
./compilar.sh      # buscador.jar sortzen du javac-ekin
./probar.sh        # proba automatikoak
./ejecutar.sh --buscar biblioteca
java -jar buscador.jar --listar --tipo persona
java -jar buscador.jar            # modu interaktiboa: «biblioteca», «personas», «salir»
```

## Windows — .NET 🪟

.NET 8 SDK edo berriagoa behar du ([dotnet.microsoft.com](https://dotnet.microsoft.com/download)).

```bat
cd windows-dotnet
probar-windows.bat
compilar-windows.bat
ejecutar-windows.bat --buscar alcalde
publish\BuscadorAytoBoadilla.exe --listar --tipo servicio
```

.NET bertsioa multiplataforma da (kontsola): kode bera Linuxen ere
probatzen da `../windows-dotnet/probar.sh` scriptarekin. Aproposa da
irakaskuntzarako.

## Aukerak (berdinak Java-n eta .NET-en)

| Aukera | Zer egiten duen |
|---|---|
| `--buscar <testua...>` | Izenan, karguan, telefonoan, posta elektronikoan, helbidean eta oharretan bilatzen du. Azenturik eta maiuskularik gabe; hitz anitzek denek bat etorri behar dute (AND). |
| `--listar [--tipo servicio\|persona]` | Guztia zerrendatzen du, edo zerbitzuak / pertsonak bakarrik. |
| `--tipo servicio\|persona` | Bilaketa bat iragazten du. |
| `--idioma es\|en\|eu\|ast` | Interfazea gaztelaniaz, ingelesez, euskaraz edo asturieraz (bable). |
| `--datos <csv bidea>` | Beste CSV bat. Lehenetsita `../datos/contactos.csv` aurkitzen du. |
| `--exportar <fitxategia.csv> [kontsulta]` | Emaitza CSV gisa gordetzen du. |
| `--ayuda` | Laguntza. Argumenturik gabe: modu interaktiboa. |

Irteera kodeak: `0` ondo · `1` erabilera/datu errorea · `2` emaitzarik ez.

## Datuak eguneratzea

Editatu `datos/contactos.csv` bakarrik (`;` bereizlea, 10 zutabe; ikus
gida), exekutatu `python3 herramientas/validar-datos.py` (JSON-a
berrasortzen du) eta kitto: bi programeek fitxategi bera irakurtzen dute,
berriz konpilatu beharrik gabe.

## Ikasteko

Jarraitu [euskaran idatzitako gida didaktikoa](guia-didactica-eu.md):
kontzeptuak, Java↔C# konparaketa, urratsez urratseko ariketak eta
arazoen konponbidea. GitHub⇄GitLab ispilua: [MIRROR.md](MIRROR.md).
