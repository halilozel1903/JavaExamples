#!/usr/bin/env bash
# Runs one example, or all of them: ./run-examples.sh [oop.PhoneExample]
set -euo pipefail
cd "$(dirname "$0")"

mvn -q compile
if [ $# -gt 0 ]; then
  examples=("$1")
else
  mapfile -t examples < <(cd src/main/java && find . -name '*.java' | sort | sed 's|^\./||; s|\.java$||; s|/|.|g')
fi
for example in "${examples[@]}"; do
  echo "== $example"
  java -cp target/classes "$example"
done
