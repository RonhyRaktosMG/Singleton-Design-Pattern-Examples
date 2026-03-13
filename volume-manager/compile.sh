#!/usr/bin/env bash

# dossier où se trouve le script
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"

SRC_DIR="$SCRIPT_DIR/src"
BIN_DIR="$SCRIPT_DIR/bin"

# créer bin si nécessaire
mkdir -p "$BIN_DIR"

# compiler tous les .java
find "$SRC_DIR" -name "*.java" -print0 | xargs -0 javac -d "$BIN_DIR"