#!/usr/bin/env bash
set -e
rm -rf build
javac -d build $(find src -name '*.java')
java -cp build Main "$@"
