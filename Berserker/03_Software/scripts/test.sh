#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p build/test
javac -encoding UTF-8 -d build/test $(find src tests -name "*.java")
java -cp build/test com.berserker.PruebasFactoryMethod
