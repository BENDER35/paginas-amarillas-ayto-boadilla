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

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
