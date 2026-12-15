#!/usr/bin/env bash
# Run from anywhere. Always restore into a new temporary directory.
set -euo pipefail
B="$(cd "$(dirname "$0")/.." && pwd)"
W="$(mktemp -d)"
echo "Diagnostic output in $W"
mkdir "$W/game" "$W/screens"
cd "$W/game"
if [[ -f "$B/start.tar.gz" && -f "$B/raw/original.sha256" ]]; then
    tar -xzf "$B/start.tar.gz"
    shasum -a 256 -c "$B/raw/original.sha256"
else
    repo=$(git -C "$B" rev-parse --show-toplevel)
    git -C "$repo" archive aafa5b08990dd978252702cd1b0349a725ce3448 | tar -xf -
    shasum -a 256 -c "$B/raw/tracked.sha256"
fi
M=(mvn -B)
if [[ -n "${CACHE:-}" ]]; then M+=("-Dmaven.repo.local=$CACHE" -o); fi
"${M[@]}" clean verify
J=org.jacoco:jacoco-maven-plugin:0.8.14
"${M[@]}" "$J:prepare-agent" test "$J:report"
cp target/site/jacoco/jacoco.csv "$W/"
javac --release 17 -cp target/classes -d "$W" "$B/tools/"{Matches,Probes}.java
CP="target/classes:$W"
java -cp "$CP" Probes >/dev/null 2>"$W/probes.txt"
diff -u "$B/raw/probes.txt" "$W/probes.txt"
if [[ -f "$B/raw/matches.csv" ]]; then
    java -cp "$CP" Matches "$B/raw/matches.csv"
fi
java -cp "$CP" Matches >"$W/matches.csv" 2>"$W/timing.txt"
java -cp "$CP" Matches "$W/matches.csv"
if [[ "${DESKTOP:-0}" == 1 ]]; then
    FX=$(find "${CACHE:-$HOME/.m2/repository}/org/openjfx" -name '*-21.0.11-mac-aarch64.jar' | paste -sd: -)
    OPT=(--module-path "$FX" --add-modules javafx.controls -cp "$CP")
    javac --release 17 "${OPT[@]}" -d "$W" "$B/tools/Desktop.java"
    java "${OPT[@]}" Desktop "$W/screens" >/dev/null 2>"$W/desktop.txt"
fi
cd "$W"
python3 "$B/tools/report.py" >summary.txt
cat summary.txt
