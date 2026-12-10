namespace BuscadorAytoBoadilla;

/// <summary>
/// Pruebas automáticas sin dependencias (se ejecutan con: --pruebas).
/// Mismos casos que Pruebas.java: si algo cambia en una versión,
/// la otra lo detecta. Código de salida 1 si hay fallos.
/// </summary>
public static class Pruebas
{
    private static int _fallos;
    private static void Ok(string nombre, bool cond)
    {
        Console.WriteLine((cond ? "  OK   " : "  FALLO") + " " + nombre);
        if (!cond) _fallos++;
    }

    public static int Ejecutar(List<Contacto> d, string? datosRuta)
    {
        _fallos = 0;
        Console.WriteLine("Contactos cargados: " + d.Count);
        Ok("carga > 70 contactos (servicios + personas)", d.Count > 70);
        Ok("hay personas", d.Any(c => c.Tipo == "persona"));
        Ok("hay servicios", d.Any(c => c.Tipo == "servicio"));
        Ok("todos con id y nombre", d.All(c => !string.IsNullOrWhiteSpace(c.Id) && !string.IsNullOrWhiteSpace(c.Nombre)));
        Ok("todos con fuente oficial", d.All(c => c.Fuente.Contains("ayuntamientoboadilladelmonte.org")));

        var alcalde = Buscador.Buscar(d, "alcalde", null);
        Ok("buscar 'alcalde' encuentra resultados", alcalde.Count > 0);
        Ok("'alcalde' encuentra a Javier Úbeda", alcalde.Any(c => c.Nombre.Contains("Úbeda")));

        var ubeda = Buscador.Buscar(d, "ubeda", "persona");
        Ok("'ubeda' sin acento encuentra a Úbeda (persona)", ubeda.Count == 1 && ubeda[0].Nombre.Contains("Úbeda"));
        Ok("'ÚBEDA' en mayúsculas también encuentra", Buscador.Buscar(d, "ÚBEDA", null).Count > 0);

        Ok("buscar por teléfono 916349300", Buscador.Buscar(d, "916349300", null).Count >= 5);
        var biblioteca = Buscador.Buscar(d, "biblioteca", "servicio");
        Ok("'biblioteca' solo servicios", biblioteca.Count > 0 && biblioteca.All(c => c.Tipo == "servicio"));
        Ok("consulta imposible -> lista vacía (no excepción)", Buscador.Buscar(d, "xyzzy-inexistente-123", null).Count == 0);
        var dos = Buscador.Buscar(d, "policia local", null);
        Ok("búsqueda con dos términos (AND)", dos.Count > 0 && dos.All(c => Buscador.Normalizar(c.Haystack()).Contains("local")));

        string[] extra = datosRuta != null ? new[] { "--datos", datosRuta } : Array.Empty<string>();
        int Salir(string[] a) => Program.Ejecutar(a.Concat(extra).ToArray());
        Ok("Main --buscar alcalde sale 0", Salir(new[] { "--buscar", "alcalde" }) == 0);
        Ok("Main sin resultados sale 2", Salir(new[] { "--buscar", "xyzzy-inexistente-123" }) == 2);
        Ok("Main --ayuda sale 0", Salir(new[] { "--ayuda" }) == 0);
        Ok("Main --listar --tipo persona sale 0", Salir(new[] { "--listar", "--tipo", "persona" }) == 0);
        Ok("Main --idioma en --buscar sale 0", Salir(new[] { "--buscar", "biblioteca", "--idioma", "en" }) == 0);
        Ok("Main --exportar crea el fichero", Salir(new[] { "--exportar", "prueba-export.csv", "--buscar", "cultura" }) == 0
                && File.ReadAllLines("prueba-export.csv").Length >= 2);
        Ok("Main opción desconocida sale 1", Salir(new[] { "--opcion-rara" }) == 1);

        Console.WriteLine(_fallos == 0 ? "\nTODAS LAS PRUEBAS PASAN ✅" : "\nFALLOS: " + _fallos + " ❌");
        return _fallos == 0 ? 0 : 1;
    }
}
