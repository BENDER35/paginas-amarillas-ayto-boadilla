package es.aytoboadilla.paginasamarillas;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Textos de la interfaz en español, inglés, euskera y asturiano (bable).
 * Los datos (nombres, cargos) permanecen en castellano porque son nombres
 * propios y denominaciones oficiales; la interfaz sí cambia de idioma.
 */
public final class Idioma {
    private final String codigo;
    private final Map<String, String> t;

    private Idioma(String codigo, Map<String, String> t) { this.codigo = codigo; this.t = t; }

    public String get(String clave) { return t.getOrDefault(clave, clave); }
    public String codigo() { return codigo; }

    public static Idioma de(String codigo) {
        String c = codigo == null ? "es" : codigo.toLowerCase();
        return switch (c) {
            case "en", "english" -> new Idioma("en", EN);
            case "eu", "euskera", "basque" -> new Idioma("eu", EU);
            case "ast", "bable", "asturiano", "asturian" -> new Idioma("ast", AST);
            default -> new Idioma("es", ES);
        };
    }


    /** Map.of solo admite 10 pares; este helper admite los que hagan falta. */
    static Map<String, String> crearMapa(String... pares) {
        Map<String, String> m = new LinkedHashMap<>();
        for (int i = 0; i + 1 < pares.length; i += 2) m.put(pares[i], pares[i + 1]);
        return Map.copyOf(m);
    }

    static final Map<String, String> ES = crearMapa(
        "titulo", "Páginas Amarillas — Ayuntamiento de Boadilla del Monte",
        "fuente", "Fuente: ayuntamientoboadilladelmonte.org (verificado 2026-12-10). Comprueba el dato en la web oficial antes de usarlo.",
        "resultados", "resultados",
        "sinResultados", "Sin resultados para esa búsqueda. Prueba con menos palabras o con --listar.",
        "prompt", "buscar> ",
        "ayudaInter", "Escribe un término (ej: alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exportado a", "cargados", "contactos cargados",
        "uso", """
            Uso:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos ruta/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <texto...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <fichero.csv> [consulta...]
              java -jar buscador.jar --ayuda
            Sin argumentos arranca el modo interactivo. La búsqueda ignora
            acentos y mayúsculas: «ubeda» encuentra a «Úbeda».
            """);

    static final Map<String, String> EN = crearMapa(
        "titulo", "Yellow Pages — Boadilla del Monte Town Hall",
        "fuente", "Source: ayuntamientoboadilladelmonte.org (verified 2026-12-10). Please check the official website before use.",
        "resultados", "results",
        "sinResultados", "No results for that search. Try fewer words or --listar.",
        "prompt", "search> ",
        "ayudaInter", "Type a term (e.g. alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' or 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exported to", "cargados", "contacts loaded",
        "uso", """
            Usage:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos path/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <text...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <file.csv> [query...]
              java -jar buscador.jar --ayuda
            With no arguments it starts interactive mode. Search ignores
            accents and case: "ubeda" finds "Úbeda".
            """);

    static final Map<String, String> EU = crearMapa(
        "titulo", "Orri Horiak — Boadillako Mendearen Udaletxea",
        "fuente", "Iturria: ayuntamientoboadilladelmonte.org (2026-12-10 egiaztatua). Erabili aurretik egiaztatu datua webgune ofizialean.",
        "resultados", "emaitza",
        "sinResultados", "Ez dago emaitzarik bilaketa horretarako. Saiatu hitz gutxiagorekin edo --listar aukerarekin.",
        "prompt", "bilatu> ",
        "ayudaInter", "Idatzi termino bat (adib. alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' edo 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Esportatua hona", "cargados", "kontaktu kargatuak",
        "uso", """
            Erabilera:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos bidea/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <testua...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <fitxategia.csv> [kontsulta...]
              java -jar buscador.jar --ayuda
            Argumenturik gabe modu interaktiboa irekitzen da. Bilaketak
            azentuak eta maiuskulak alde batera uzten ditu: «ubeda» hitzak
            «Úbeda» aurkitzen du.
            """);

    static final Map<String, String> AST = crearMapa(
        "titulo", "Páxines Marielles — Conceyu de Boadilla del Monte",
        "fuente", "Fonte: ayuntamientoboadilladelmonte.org (verificáu'l 2026-12-10). Comprueba'l datu na web oficial enantes d'usalu.",
        "resultados", "resultaos",
        "sinResultados", "Ensin resultaos pa esa busqueda. Prueba con menos pallabres o con --listar.",
        "prompt", "buscar> ",
        "ayudaInter", "Escribi un términu (ex: alcalde, biblioteca, 91634), 'listar', 'servicios', 'personas', 'ayuda' o 'salir'.",
        "salir", "salir", "listar", "listar", "servicios", "servicios", "personas", "personas", "ayuda", "ayuda",
        "exportado", "Exportáu a", "cargados", "contactos cargaos",
        "uso", """
            Usu:
              java -jar buscador.jar [--idioma es|en|eu|ast] [--datos ruta/contactos.csv]
              java -jar buscador.jar --listar [--tipo servicio|persona]
              java -jar buscador.jar --buscar <testu...> [--tipo servicio|persona]
              java -jar buscador.jar --exportar <ficheru.csv> [consulta...]
              java -jar buscador.jar --ayuda
            Ensin argumentos arranca'l mou interactivu. La busqueda
            ignora acentos y mayuscules: «ubeda» atopa a «Úbeda».
            """);
}
