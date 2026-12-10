# Gida didaktikoa — Boadillako Mendearen Orri Horiak

> Nori zuzendua: ordenagailua erabiltzen dakienari eta bi hizkuntzatan
> (Linuxerako Java eta Windows-erako C#/.NET) datu **berak** partekatzen
> dituen bilatzaile soil bat nola funtzionatzen duen urratsez urrats
> ulertu nahi duenari. 1–3. kapituluak jarraitzeko ez duzu programatzen
> jakin beharrik.

## 1. Arazoa, hitz arruntetan

«Bibliotekaren telefonoa behar dut» edo «nor arduratzen da Osasunaz?».
Irtenbidea ez da 77 kontaktu memorizatzea: taula batean (kalkulu-orri edo
CSV fitxategia) gordetzea eta irakurtzen duen eta galderei erantzuten dien
programa idaztea da. Hain zuzen ere, hori da proiektu hau.

## 2. Datuak: 10 zutabeko taula

`datos/contactos.csv` testu arrunta da, `;` bereizleekin (puntu eta koma,
helbideek koma dutelako). Lerro bakoitza kontaktu bat da:

```
id;tipo;nombre;cargo_area;telefono;email;direccion;horario;notas;fuente
P01;persona;Javier Úbeda Liébana;Alcalde-Presidente;916349311;alcalde@...;...
```

- `tipo` = `servicio` (sail, zentro…) edo `persona` (alkatea, zinegotziak).
- Azken zutabea, `fuente` (iturria), datu bakoitza atera den URL ofiziala
  da. Iturririk gabeko datua isilpean iraungitzen da; iturriarekin, beti
  egiaztatu daiteke.

**Ariketa 1.** Ireki CSV-a testu-editore batekin. Aldatu telefono bat,
gorde, exekutatu bilatzailea eta egiaztatu aldaketa aurkitzen duela *ezertuko
berriz konpilatu gabe*. Horretarako datuak eta programa bereizten dira.

## 3. Bilaketaren ideia: normalizatu

«ubeda» bilatzeak «Úbeda» aurkitu behar du. Horregatik, alderatu aurretik,
bi programek testua minuskula bihurtzen dute eta azentuak kentzen dizkiote
(*normalizazioa*):

- Java: `Normalizer` + `\p{Mn}` markak kentzea (ikus `Buscador.java`).
- C#: `Normalize(FormD)` + `NonSpacingMark` baztertzea (ikus `Buscador.cs`).

Bilaketa «AND» da: `policia local` idazten baduzu, fitxak bi hitzak izan
behar ditu.

**Ariketa 2.** Bi programetan saiatu: `ubeda`, `ÚBEDA`, `UBEDA` eta alderatu.
Ondoren saiatu `xyzzy`: emaitzarik ez, eta irteera kodea 2.

## 4. Proiektuaren mapa (2 programa, taula 1)

```
datos/contactos.csv          ← datu iturri BAKARRA (77 errenkada)
linux-java/src/.../          Contacto, Buscador, Datos, Idioma, Main        (Java)
windows-dotnet/.../*.cs      Contacto, Buscador, Datos, Idioma, Program, Pruebas  (C#)
herramientas/                balidatzailea eta JSON sortzailea (Python)
```

Java/C# bikote bakoitzak gauza bera egiten du logika berarekin, hizkuntzak
kasu erreal batean alderatzeko:

| Kontzeptua | Java | C# / .NET |
|---|---|---|
| Fitxa aldaezina | `record Contacto(...)` | `record Contacto(...)` |
| Azentuak kendu | `Normalizer` NFD + `\p{Mn}` | `Normalize(FormD)` + `NonSpacingMark` |
| UTF-8 lerroak irakurri | `Files.readAllLines(..., UTF_8)` | `File.ReadAllLines(..., UTF8)` |
| Sarrera puntua | `Main.main(String[])` | `Program.Main(string[])` |
| Kode batekin irten | `System.exit(n)` | `Main`-etik `return n` |
| Modu interaktiboa | `Scanner` | `Console.ReadLine()` |

**Ariketa 3.** Ireki `Buscador.java` eta `Buscador.cs` elkarren ondoan eta
aurkitu bi normalizazioak. Sei lerro bakoitzean: kontzeptu bera, liburutegi
ezberdina.

## 5. Konpilatu eta exekutatu

### Linux (Java)

```bash
cd linux-java && ./compilar.sh      # javac --release 17 + jar (Mavenik eta internetik gabe)
./ejecutar.sh --buscar biblioteca   # edo zuzenean: java -jar buscador.jar --buscar biblioteca
python3 ../herramientas/validar-datos.py   # lehenik: taula balidatu
```

`.jar`-ak `contactos.csv` bilatzen du `datos/`, `../datos/` karpetetan edo
`--datos` aukerarekin. `pom.xml` bat ere badago Maven nahiago baduzu
(`mvn package`).

### Windows (.NET)

PowerShell-en edo CMD-n, `windows-dotnet\` karpetan:

```bat
probar-windows.bat      REM proba automatikoak
compilar-windows.bat    REM publish\BuscadorAytoBoadilla.exe sortzen du
ejecutar-windows.bat --buscar alcalde
```

`.exe`-a kontsolakoa da, Linuxen bezala: sintaxi bera
`--buscar`, `--listar`, `--tipo servicio|persona`, `--idioma es|en|eu|ast`.
.NET 10 bakarrik instalatuta baduzu, proiektua (net8.0 + `RollForward`)
berdin funtzionatzen du; Windows «arrunt» batean .NET 8 runtime-a nahikoa da.

## 6. Probak: segurtasun sarea

`probar-todo.sh`-ak (Linux/macOS) edo `.bat` fitxategiek (Windows) proba
multzo bera egiten dute bi programetan: 70 kontaktu baino gehiago kargatzea,
azenturik gabeko «ubeda»-k Úbeda aurkitzea, telefonoz bilatzea, motaren
arabera iragaztea, emaitzarik ezaren kasua, 0/1/2 irteera kodeak eta
ingelesezko interfazea.

**Ariketa 4.** Apurtu zerbait nahita (ezabatu eremu bat CSV errenkada
batetik) eta exekutatu `python3 herramientas/validar-datos.py`: errenkada
eta eremu kopurua izendatuz huts egin behar du. Ondoren konpondu.
*Apurtu → errorea irakurri → konpondu* ziklo hori da programatzea.

**Ariketa 5.** Gehitu webgune ofizialean argitaratutako pertsona erreal bat:
kopiatu errenkada bat id berri batekin (`P20`), balidatu, JSON-a berriz
sortu eta bilatu haren abizena azenturik gabe. Datu berri bat argitaratu
berri duzu… berriz konpilatu gabe.

## 7. Interfazearen hizkuntzak

`--idioma eu` aukerak programaren testuak (laguntza, abisuak) euskarara
aldatzen ditu (`es|en|eu|ast`). Izen propioak eta kargu ofizialak **ez** dira
itzultzen: «Concejal-delegado de Sanidad» titulu ofiziala da, eta itzultzeak
datu faltsu bat sortuko luke. Ikus [README.eu.md](README.eu.md).

## 8. Ohiko arazoak (eta konponbideak)

| Sintoma | Kausa probablea | Konponbidea |
|---|---|---|
| `No se encuentra contactos.csv` | Proiektuaren karpetatik kanpo exekutatu duzu | Exekutatu errokarpetatik edo `linux-java/`-tik, edo pasa `--datos ../datos/contactos.csv` |
| `Fila N con X campos (se esperaban 10)` | `;` bat ahaztu duzu (eremu hutsak ere beren `;` behar dute) | Kontatu bereizleak: telefono hutsak **lau** `;` jarraian behar ditu oharren aurretik |
| `â€¦` edo azentu arraroak | CSV-a beste kodetze batean gorde da | Gorde **UTF-8** gisa; bi programeek UTF-8 irakurtzen dute |
| Windows-en «dotnet no se reconoce» | SDK falta da | Instalatu .NET 8 LTS https://dotnet.microsoft.com/download helbidetik |
| «ubeda»-k ez du ezer aurkitzen | Komarik gabeko karaktereak, adib. `ubeda,` | Kendu puntuazioa: bilaketa hitz bakanek egiten da |
| Java: `javac` ez da aurkitu | JDK ez dago instalatuta (runtime-a bakarrik) | `sudo apt install default-jdk` (Debian/Ubuntu) edo ohiko pakete-kudeatzailea |

## 9. Ikasten jarraitzeko

1. Esportatu (`--exportar resultado.csv`) eta ireki emaitza kalkulu-orri batean.
2. Gehitu `--campo telefono` aukera bat telefono eremuan bakarrik bilatzeko.
3. Bihurtu modu interaktiboa leiho grafiko txiki bat (Swing Java-n,
   WPF/WinForms .NET-en) `Buscador` bere horretan berrerabiliz.
4. Argitaratu aldaketak bi urruneko kopietan: ikus [MIRROR.md](MIRROR.md).

*Datu ofizialak 2026-12-10ean egiaztatuak ayuntamientoboadilladelmonte.org
webgunean. Proiektu independentea, udaletxearekin loturarik gabea.*
