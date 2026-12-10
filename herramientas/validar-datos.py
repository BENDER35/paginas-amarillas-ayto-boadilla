#!/usr/bin/env python3
"""Valida datos/contactos.csv y que el JSON derivado esté al día.

Uso:  python3 herramientas/validar-datos.py   (sale 1 si algo falla)
"""
import csv, json, re, subprocess, sys, pathlib

raiz = pathlib.Path(__file__).resolve().parent.parent
fallos = []
def ok(cond, msg):
    print(("  OK   " if cond else "  FALLO") + " " + msg)
    if not cond: fallos.append(msg)

filas = list(csv.DictReader((raiz/"datos/contactos.csv").open(encoding="utf-8"), delimiter=";"))
ok(len(filas) > 70, f">70 filas ({len(filas)})")
ok(all(re.fullmatch(r"[SP]\d{2}", f["id"].strip()) for f in filas), "ids con formato S##/P##")
ok(len({f["id"].strip() for f in filas}) == len(filas), "ids únicos")
ok(all(f["tipo"].strip() in ("servicio","persona") for f in filas), "tipo siempre servicio|persona")
ok(all(f["fuente"].strip().startswith("https://ayuntamientoboadilladelmonte.org") for f in filas), "fuente oficial en todas las filas")
ok(all(not f["nombre"].strip() for f in filas) == False, "ningún nombre vacío")
ok(sum(f["tipo"].strip()=="persona" for f in filas) >= 18, ">=18 personas de referencia")
ok(sum(f["tipo"].strip()=="servicio" for f in filas) >= 55, ">=55 servicios/concejalías")
tel = re.compile(r"^[\d\s/+\-()]+$")
ok(all(tel.match(f["telefono"].strip() or "1") for f in filas), "teléfonos con caracteres válidos")
ok(any("Úbeda" in f["nombre"] for f in filas), "está el alcalde (Javier Úbeda Liébana)")

subprocess.run([sys.executable, str(raiz/"herramientas/generar-json.py")], check=True)
datos_json = json.loads((raiz/"datos/contactos.json").read_text(encoding="utf-8"))
ok(datos_json["total"] == len(filas), "JSON derivado sincronizado con el CSV")

print("\nDATOS VÁLIDOS ✅" if not fallos else f"\nFALLOS: {len(fallos)} ❌")
sys.exit(1 if fallos else 0)
