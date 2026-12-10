#!/usr/bin/env sh
set -eu
VERSION=8.13
BASE="${GRADLE_USER_HOME:-$HOME/.gradle}/wrapper/dists/ruyaname/gradle-$VERSION"
BIN="$BASE/gradle-$VERSION/bin/gradle"
if [ ! -x "$BIN" ]; then
 mkdir -p "$BASE"
 ZIP="$BASE/gradle-$VERSION-bin.zip"
 if [ ! -f "$ZIP" ]; then curl -fL "https://services.gradle.org/distributions/gradle-$VERSION-bin.zip" -o "$ZIP"; fi
 unzip -q -o "$ZIP" -d "$BASE"
fi
exec "$BIN" "$@"
