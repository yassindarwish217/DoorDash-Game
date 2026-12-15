#!/usr/bin/env bash
# Builds (if needed) and launches Doorway Derby through the Maven Wrapper.
# Needs only a JDK 17 or newer: the wrapper downloads Maven and Maven resolves JavaFX for this OS.
set -euo pipefail
cd "$(dirname "$0")"
exec ./mvnw -q javafx:run "$@"
