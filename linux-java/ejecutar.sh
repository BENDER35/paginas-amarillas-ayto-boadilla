#!/usr/bin/env bash
# Uso: ./ejecutar.sh [--buscar biblioteca|--listar|--idioma en ...]
set -euo pipefail
cd "$(dirname "$0")"
[ -f buscador.jar ] || ./compilar.sh
exec java -jar buscador.jar "$@"
