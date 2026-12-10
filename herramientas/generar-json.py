#!/usr/bin/env python3
"""Genera datos/contactos.json a partir de datos/contactos.csv (fuente única).

Uso:  python3 herramientas/generar-json.py
El JSON es un derivado: no lo edites a mano, edita el CSV y vuelve a generar.
"""
import csv, json, pathlib, unicodedata

raiz = pathlib.Path(__file__).resolve().parent.parent
csv_path = raiz / "datos" / "contactos.csv"
json_path = raiz / "datos" / "contactos.json"

con_csv = csv_path.open(encoding="utf-8", newline="")
filas = []
for i, f in enumerate(csv.DictReader(con_csv, delimiter=";"), start=2):
    f = {k.strip(): (v or "").strip() for k, v in f.items()}
    assert f["id"] and f["nombre"] and f["tipo"] in ("servicio", "persona"), f"Fila {i} inválida: {f}"
    assert "ayuntamientoboadilladelmonte.org" in f["fuente"], f"Fila {i} sin fuente oficial: {f}"
    filas.append(f)

salida = {
    "descripcion": "Contactos y personas de referencia del Ayuntamiento de Boadilla del Monte",
    "fuente": "https://ayuntamientoboadilladelmonte.org/contacto",
    "verificado": "2026-12-10",
    "nota": "Comprueba el dato en la web oficial antes de usarlo. Generado desde contactos.csv con herramientas/generar-json.py",
    "total": len(filas),
    "contactos": filas,
}
json_path.write_text(json.dumps(salida, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
print(f"OK: {len(filas)} contactos -> {json_path}")
