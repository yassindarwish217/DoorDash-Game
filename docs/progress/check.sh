#!/bin/sh
# Native Goal 09 walk-through in three separate launches on an isolated profile.
# Needs FX: the JavaFX 21 lib directory, or the base, controls and graphics JARs joined with ':'.
# Run `mvn clean verify` first so target/classes is current.
set -eu
out=target/progress-check
home="$out/home"
rm -rf "$out"
mkdir -p "$out/classes" "$home"
javac --release 17 --module-path "$FX" --add-modules javafx.controls \
  -cp target/classes -d "$out/classes" docs/progress/tools/ProgressCheck.java
run() {
  java --module-path "$FX" --add-modules javafx.controls \
    -Ddoorwayderby.home="$home" -cp target/classes:"$out/classes" \
    game.gui.controller.ProgressCheck "$out/screens" "$1"
}
run first
run second
# Damage every file between launches: a half-written save and backup, a cut statistics file and
# preferences with a broken escape.
for f in "$home/match.save" "$home/match.save.bak"; do
  [ -f "$f" ] && head -c 120 "$f" > "$f.cut" && mv "$f.cut" "$f"
done
head -c 60 "$home/profile.stats" > "$home/profile.cut" && mv "$home/profile.cut" "$home/profile.stats"
printf 'master=\\u12G4\n' > "$home/playback.properties"
run third
ls "$home"
