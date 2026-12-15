#!/bin/bash
# Compile and run from the terminal (macOS / Linux)
mkdir -p bin
javac -d bin src/main/*.java src/model/*.java src/service/*.java src/ui/*.java && java -cp bin main.Main
