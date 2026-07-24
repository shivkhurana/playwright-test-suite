#!/usr/bin/env bash
set -euo pipefail

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

mkdir -p "$PROJECT_DIR/src/main/java/utils" \
         "$PROJECT_DIR/src/test/java/pages" \
         "$PROJECT_DIR/src/test/java/tests" \
         "$PROJECT_DIR/src/test/resources" \
         "$PROJECT_DIR/.github/workflows"

echo "Created Playwright POM workspace structure at $PROJECT_DIR"
