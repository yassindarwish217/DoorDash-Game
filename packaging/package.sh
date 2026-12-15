#!/usr/bin/env bash
# Builds a self-contained Doorway Derby application with jpackage: a Java runtime trimmed by jlink,
# the JavaFX modules for this machine, the game JAR and the original icon. No JavaFX SDK needed.
#
# Usage (from anywhere):  bash packaging/package.sh [app-image|dmg|pkg|deb|rpm]
# Default type: app-image (an unpacked .app on macOS, a folder on Linux).
# Needs a full JDK 17+ with jpackage on PATH or in JAVA_HOME. jpackage only builds for the OS it runs on.
# Output: target/dist/  (for example target/dist/Doorway Derby.app on macOS)
set -euo pipefail

root="$(cd "$(dirname "$0")/.." && pwd)"
cd "$root"
type="${1:-app-image}"
jpackage_bin="${JAVA_HOME:+$JAVA_HOME/bin/}jpackage"
command -v "$jpackage_bin" >/dev/null || { echo "jpackage not found: install a JDK 17+ and set JAVA_HOME" >&2; exit 1; }

version=$(sed -n 's|^    <version>\(.*\)</version>|\1|p' pom.xml | head -1)
app_version="${version%%-*}"
work=target/jpackage

# 1. Build and test (clean also removes earlier packaging output). MVN_ARGS lets CI or an offline machine add flags, e.g. MVN_ARGS="-o".
./mvnw -B ${MVN_ARGS:-} clean verify
mkdir -p "$work/input" "$work/modules"
cp "target/doorway-derby-$version.jar" "$work/input/"

# 2. The JavaFX modules Maven resolved for this OS (the classifier JARs hold the native code).
./mvnw -B -q ${MVN_ARGS:-} org.apache.maven.plugins:maven-dependency-plugin:3.8.1:copy-dependencies \
    -DincludeScope=runtime -DincludeGroupIds=org.openjfx -DoutputDirectory="$work/all"
for jar in "$work"/all/*.jar; do
    # Skip the empty placeholder JARs without a platform classifier.
    basename "$jar" | grep -Eq '^javafx-[a-z]+-[0-9.]+\.jar$' || cp "$jar" "$work/modules/"
done
ls "$work/modules"/*.jar >/dev/null

# 3. Icon for this OS.
case "$(uname -s)" in
    Darwin) icon=packaging/icons/doorway-derby.icns; extra=(--mac-package-identifier io.github.yassindarwish217.doorwayderby --mac-package-name "Doorway Derby" --mac-app-category board-games) ;;
    Linux)  icon=packaging/icons/doorway-derby-1024.png; extra=(--linux-package-name doorway-derby --linux-shortcut --linux-menu-group Game) ;;
    *)      icon=packaging/icons/doorway-derby.ico; extra=(--win-menu --win-shortcut) ;;
esac
[ "$type" = app-image ] && [ "$(uname -s)" = Linux ] && extra=()

# 4. Package. JavaFX goes into the runtime image as real modules; the game stays on the class path.
"$jpackage_bin" --type "$type" \
    --name "Doorway Derby" \
    --app-version "$app_version" \
    --vendor "Yassin Darwish" \
    --description "Doorway Derby: a monster-factory race board game in JavaFX" \
    --copyright "Copyright 2026 Yassin Darwish" \
    --icon "$icon" \
    --input "$work/input" \
    --main-jar "doorway-derby-$version.jar" \
    --main-class game.gui.Main \
    --module-path "$work/modules" \
    --add-modules javafx.controls,java.desktop \
    --jlink-options "--strip-debug --no-header-files --no-man-pages --strip-native-commands" \
    --java-options "--enable-native-access=javafx.graphics" \
    --dest target/dist \
    "${extra[@]}"

echo "Packaged:"
ls -1 target/dist
