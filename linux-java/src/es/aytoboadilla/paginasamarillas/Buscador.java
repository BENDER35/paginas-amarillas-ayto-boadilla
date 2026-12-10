package es.aytoboadilla.paginasamarillas;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Búsqueda insensible a mayúsculas y a acentos.
 * Ejemplo: "ubeda", "ÚBEDA" y "Ubeda" encuentran a "Javier Úbeda Liébana".
 * Todos los términos de la consulta deben aparecer en la ficha (lógica AND).
 */
public final class Buscador {
    private Buscador() {}

    public static String normalizar(String texto) {
        if (texto == null) return "";
        String n = Normalizer.normalize(texto, Normalizer.Form.NFD);
        n = n.replaceAll("\\p{Mn}+", "");          // quita las marcas diacríticas (acentos)
        return n.toLowerCase(Locale.ROOT).trim();
    }

    /** typeFilter: null, "" = todos; "servicio" o "persona". */
    public static List<Contacto> buscar(List<Contacto> datos, String consulta, String tipoFiltro) {
        String q = normalizar(consulta);
        String tipo = tipoFiltro == null ? "" : normalizar(tipoFiltro);
        List<Contacto> out = new ArrayList<>();
        for (Contacto c : datos) {
            if (!tipo.isBlank() && !normalizar(c.tipo()).equals(tipo)) continue;
            if (q.isBlank()) { out.add(c); continue; }
            String h = normalizar(c.haystack());
            boolean ok = true;
            for (String termino : q.split("\\s+")) {
                if (!h.contains(termino)) { ok = false; break; }
            }
            if (ok) out.add(c);
        }
        return out;
    }
}
