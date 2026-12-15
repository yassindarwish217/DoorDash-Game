#!/bin/sh
# Goal 10 desktop profile on an isolated profile directory. Run `mvn verify` first.
# FX: the JavaFX 21 lib directory, or the base, controls and graphics JARs joined with ':'.
# Usage: FX=... sh docs/quality/perf.sh [output dir] [navigation cycles]
set -eu
out=${1:-target/quality/perf}
cycles=${2:-40}
rm -rf "$out"
mkdir -p "$out/classes" "$out/home"
javac --release 17 --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes -d "$out/classes" docs/quality/tools/PerfCheck.java
java -Xmx512m --module-path "$FX" --add-modules javafx.controls \
  -Ddoorwayderby.home="$out/home" -cp target/classes:"$out/classes" \
  game.gui.controller.PerfCheck "$out" "$cycles"
