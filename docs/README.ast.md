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

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
