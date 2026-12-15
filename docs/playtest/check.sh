#!/bin/sh
# Goal 11 hands-on review of the real JavaFX application on an isolated profile.
# Needs FX: the JavaFX 21 lib directory, or the base, controls and graphics JARs joined with ':'.
# Run `mvn verify` first so target/classes is current.
# Usage: FX=... sh docs/playtest/check.sh <pass label> [tour|matches|stress|recovery|all] [match prefix]
set -eu
pass=${1:-pass}
what=${2:-all}
out=${OUT:-target/playtest}
mkdir -p "$out/classes"
javac --release 17 --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes -d "$out/classes" docs/playtest/tools/PlaytestCheck.java
run() {
  home="$out/home-$1-$pass"
  [ "${2:-fresh}" = fresh ] && rm -rf "$home"
  mkdir -p "$home"
  java -Xmx768m --module-path "$FX" --add-modules javafx.controls \
    -Ddoorwayderby.home="$home" -cp target/classes:"$out/classes" \
    game.gui.controller.PlaytestCheck "$out" "$1" "$pass" ${3:-}
}
case "$what" in
  tour) run tour ;;
  matches) run matches fresh "${3:-}" ;;
  stress) run stress ;;
  leak) run leak ;;
  recovery)
    run crash || true
    mv "$out/home-crash-$pass" "$out/home-recover-$pass.tmp" 2>/dev/null || true
    rm -rf "$out/home-recover-$pass"
    mv "$out/home-recover-$pass.tmp" "$out/home-recover-$pass"
    run recover keep ;;
  all)
    run tour
    run stress
    sh "$0" "$pass" recovery
    run matches ;;
esac
