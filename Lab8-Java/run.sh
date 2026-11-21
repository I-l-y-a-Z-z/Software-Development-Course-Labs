#!/usr/bin/env bash
set -euo pipefail
lab_dir="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")" && pwd)"
cd "$lab_dir"
if [[ $# -lt 1 ]]; then
    printf 'Usage: bash Lab8-Java/run.sh exercise1 [arguments...]\n'
    printf 'Or use exercise2..exercise5, collections.cardgame, collections.setoperations, collections.theatre, collections.adventure, collections.inventory\n'
    exit 1
fi
entry="$1"
shift
mkdir -p out/production/Lab8
find src -name '*.java' -print > out/sources.txt
javac --release 17 -Xlint:all -Werror -d out/production/Lab8 @out/sources.txt
java -cp out/production/Lab8 "$entry.Main" "$@"
