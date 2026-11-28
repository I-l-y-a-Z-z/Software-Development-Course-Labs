#!/usr/bin/env bash
set -e
cd -- "$(dirname -- "$0")"
mkdir -p out/production/Lab9
javac --release 17 -d out/production/Lab9 src/jdbcchallenge/Main.java
java -cp 'out/production/Lab9:lib/mysql-connector-j.jar' jdbcchallenge.Main
