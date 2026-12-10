package es.aytoboadilla.paginasamarillas;

import java.util.List;

/**
 * Pruebas automáticas sin dependencias (se ejecutan con probar.sh).
 * Si algo falla, el proceso termina con código 1 y un mensaje claro.
 * Equivalente en .NET: windows-dotnet/BuscadorAytoBoadilla/Pruebas.cs (--pruebas)
 */
public final class Pruebas {
    static int fallos = 0;
    static void ok(String nombre, boolean cond) {
        System.out.println((cond ? "  OK   " : "  FALLO") + " " + nombre);
        if (!cond) fallos++;
    }

    public static void main(String[] args) throws Exception {
        String ruta = args.length > 0 ? args[0] : null;
        List<Contacto> d = Datos.cargar(ruta);
        System.out.println("Contactos cargados: " + d.size());
        ok("carga > 70 contactos (servicios + personas)", d.size() > 70);
        ok("hay personas", d.stream().anyMatch(c -> c.tipo().equals("persona")));
        ok("hay servicios", d.stream().anyMatch(c -> c.tipo().equals("servicio")));
        ok("todos con id y nombre", d.stream().allMatch(c -> !c.id().isBlank() && !c.nombre().isBlank()));
        ok("todos con fuente oficial", d.stream().allMatch(c -> c.fuente().contains("ayuntamientoboadilladelmonte.org")));

        var alcalde = Buscador.buscar(d, "alcalde", null);
        ok("buscar 'alcalde' encuentra resultados", !alcalde.isEmpty());
        ok("'alcalde' encuentra a Javier Úbeda", alcalde.stream().anyMatch(c -> c.nombre().contains("Úbeda")));

        var ubeda = Buscador.buscar(d, "ubeda", "persona");
        ok("'ubeda' sin acento encuentra a Úbeda (persona)", ubeda.size() == 1 && ubeda.get(0).nombre().contains("Úbeda"));
        var ubeda2 = Buscador.buscar(d, "ÚBEDA", null);
        ok("'ÚBEDA' en mayúsculas también encuentra", !ubeda2.isEmpty());

        var tel = Buscador.buscar(d, "916349300", null);
        ok("buscar por teléfono 916349300", tel.size() >= 5);
        var biblioteca = Buscador.buscar(d, "biblioteca", "servicio");
        ok("'biblioteca' solo servicios", !biblioteca.isEmpty()
                && biblioteca.stream().allMatch(c -> c.tipo().equals("servicio")));
        var ninguna = Buscador.buscar(d, "xyzzy-inexistente-123", null);
        ok("consulta imposible -> lista vacía (no excepción)", ninguna.isEmpty());
        var dos = Buscador.buscar(d, "policia local", null);
        ok("búsqueda con dos términos (AND)", !dos.isEmpty()
                && dos.stream().allMatch(c -> Buscador.normalizar(c.haystack()).contains("local")));

        ok("Main --buscar alcalde sale 0", Main.ejecutar(new String[]{"--buscar", "alcalde"}) == 0);
        ok("Main sin resultados sale 2", Main.ejecutar(new String[]{"--buscar", "xyzzy-inexistente-123"}) == 2);
        ok("Main --ayuda sale 0", Main.ejecutar(new String[]{"--ayuda"}) == 0);
        ok("Main --listar --tipo persona sale 0",
                Main.ejecutar(new String[]{"--listar", "--tipo", "persona"}) == 0);
        ok("Main --idioma en --buscar sale 0",
                Main.ejecutar(new String[]{"--buscar", "biblioteca", "--idioma", "en"}) == 0);
        ok("Main opción desconocida sale 1", Main.ejecutar(new String[]{"--opcion-rara"}) == 1);

        System.out.println(fallos == 0 ? "\nTODAS LAS PRUEBAS PASAN ✅" : "\nFALLOS: " + fallos + " ❌");
        if (fallos > 0) System.exit(1);
    }
}
