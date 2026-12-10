namespace BuscadorAytoBoadilla;

/// <summary>
/// Textos de la interfaz en español, inglés, euskera y asturiano (bable).
/// Los datos (nombres y cargos oficiales) permanecen en castellano.
/// Misma tabla que Idioma.java: las dos versiones se comportan igual.
/// </summary>
public sealed class Idioma
{
    private readonly Dictionary<string, string> _t;
    public string Codigo { get; }
    private Idioma(string codigo, Dictionary<string, string> t) { Codigo = codigo; _t = t; }
    public string Get(string clave) => _t.TryGetValue(clave, out var v) ? v : clave;

    public static Idioma De(string? codigo) => codigo?.ToLowerInvariant() switch
    {
        "en" or "english" => new Idioma("en", En),
        "eu" or "euskera" or "basque" => new Idioma("eu", Eu),
        "ast" or "bable" or "asturiano" or "asturian" => new Idioma("ast", Ast),
        _ => new Idioma("es", Es),
    };

    private static readonly Dictionary<string, string> Es = new()
    {
        ["titulo"] = "Páginas Amarillas — Ayuntamiento de Boadilla del Monte",
        ["fuente"] = "Fuente: ayuntamientoboadilladelmonte.org (verificado 2026-12-10). Comprueba el dato en la web oficial antes de usarlo.",
        ["resultados"] = "resultados",
        ["sinResultados"] = "Sin resultados para esa búsqueda. Prueba con menos palabras o con --listar.",
        ["prompt"] = "buscar> ",
        ["ayudaInter"] = "Escribe un término (ej: alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        ["exportado"] = "Exportado a",
        ["cargados"] = "contactos cargados",
        ["uso"] = """
            Uso:
              BuscadorAytoBoadilla.exe [--idioma es|en|eu|ast] [--datos ruta\contactos.csv]
              BuscadorAytoBoadilla.exe --listar [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --buscar <texto...> [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --exportar <fichero.csv> [consulta...]
              BuscadorAytoBoadilla.exe --pruebas     (pruebas automáticas)
              BuscadorAytoBoadilla.exe --ayuda
            Sin argumentos arranca el modo interactivo. La búsqueda ignora
            acentos y mayúsculas: «ubeda» encuentra a «Úbeda».
            """,
    };

    private static readonly Dictionary<string, string> En = new()
    {
        ["titulo"] = "Yellow Pages — Boadilla del Monte Town Hall",
        ["fuente"] = "Source: ayuntamientoboadilladelmonte.org (verified 2026-12-10). Please check the official website before use.",
        ["resultados"] = "results",
        ["sinResultados"] = "No results for that search. Try fewer words or --listar.",
        ["prompt"] = "search> ",
        ["ayudaInter"] = "Type a term (e.g. alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' or 'salir'.",
        ["exportado"] = "Exported to",
        ["cargados"] = "contacts loaded",
        ["uso"] = """
            Usage:
              BuscadorAytoBoadilla.exe [--idioma es|en|eu|ast] [--datos path\contactos.csv]
              BuscadorAytoBoadilla.exe --listar [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --buscar <text...> [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --exportar <file.csv> [query...]
              BuscadorAytoBoadilla.exe --pruebas     (automated tests)
              BuscadorAytoBoadilla.exe --ayuda
            With no arguments it starts interactive mode. Search ignores
            accents and case: "ubeda" finds "Úbeda".
            """,
    };

    private static readonly Dictionary<string, string> Eu = new()
    {
        ["titulo"] = "Orri Horiak — Boadillako Mendearen Udaletxea",
        ["fuente"] = "Iturria: ayuntamientoboadilladelmonte.org (2026-12-10 egiaztatua). Erabili aurretik egiaztatu datua webgune ofizialean.",
        ["resultados"] = "emaitza",
        ["sinResultados"] = "Ez dago emaitzarik bilaketa horretarako. Saiatu hitz gutxiagorekin edo --listar aukerarekin.",
        ["prompt"] = "bilatu> ",
        ["ayudaInter"] = "Idatzi termino bat (adib. alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' edo 'salir'.",
        ["exportado"] = "Esportatua hona",
        ["cargados"] = "kontaktu kargatuak",
        ["uso"] = """
            Erabilera:
              BuscadorAytoBoadilla.exe [--idioma es|en|eu|ast] [--datos bidea\contactos.csv]
              BuscadorAytoBoadilla.exe --listar [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --buscar <testua...> [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --exportar <fitxategia.csv> [kontsulta...]
              BuscadorAytoBoadilla.exe --pruebas     (proba automatikoak)
              BuscadorAytoBoadilla.exe --ayuda
            Argumenturik gabe modu interaktiboa irekitzen da. Bilaketak
            azentuak eta maiuskulak alde batera uzten ditu.
            """,
    };

    private static readonly Dictionary<string, string> Ast = new()
    {
        ["titulo"] = "Páxines Marielles — Conceyu de Boadilla del Monte",
        ["fuente"] = "Fonte: ayuntamientoboadilladelmonte.org (verificáu'l 2026-12-10). Comprueba'l datu na web oficial enantes d'usalu.",
        ["resultados"] = "resultaos",
        ["sinResultados"] = "Ensin resultaos pa esa busqueda. Prueba con menos pallabres o con --listar.",
        ["prompt"] = "buscar> ",
        ["ayudaInter"] = "Escribi un términu (ex: alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        ["exportado"] = "Exportáu a",
        ["cargados"] = "contactos cargaos",
        ["uso"] = """
            Usu:
              BuscadorAytoBoadilla.exe [--idioma es|en|eu|ast] [--datos ruta\contactos.csv]
              BuscadorAytoBoadilla.exe --listar [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --buscar <testu...> [--tipo servicio|persona]
              BuscadorAytoBoadilla.exe --exportar <ficheru.csv> [consulta...]
              BuscadorAytoBoadilla.exe --pruebas     (pruebes automátiques)
              BuscadorAytoBoadilla.exe --ayuda
            Ensin argumentos arranca'l mou interactivu. La busqueda
            ignora acentos y mayuscules: «ubeda» atopa a «Úbeda».
            """,
    };
}
