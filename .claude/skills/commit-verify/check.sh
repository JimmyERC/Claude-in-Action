#!/bin/bash
# Ejecuta las pruebas y muestra el diff completo contra una base (por defecto, main).
# Termina con el código de salida de las pruebas, o con error si falla el diff.
# Uso: check.sh [base]

cd "$(dirname "${BASH_SOURCE[0]}")/../../.." || exit 1
base="${1:-main}"

echo "== Pruebas =="
./mvnw -B test
resultado=$?

echo "== Estado (?? = archivo nuevo, no aparece en el diff) =="
git status --short --untracked-files=all

echo "== Diff contra $base =="
git --no-pager diff "$base" -- || exit 1

exit $resultado
