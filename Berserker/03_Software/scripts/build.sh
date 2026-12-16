#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
rm -rf build && mkdir -p build/classes build/dist
javac -Xlint:all -Werror -encoding UTF-8 -d build/classes $(find src -name "*.java")
jar --create --file build/dist/berserker.jar --main-class com.berserker.app.Aplicacion -C build/classes .
