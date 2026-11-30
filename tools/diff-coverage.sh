#!/usr/bin/env bash
# Intersect changed production lines with JaCoCo XML coverage for api, core, component.
set -euo pipefail

BASE_REF="${1:-12.x-dev}"
ROOT="$(cd "$(dirname "$0")/.." && pwd)/org.jrebirth.af"
REPORT="$ROOT/api/target/site/jacoco/jacoco.xml"
REPORT_CORE="$ROOT/core/target/site/jacoco/jacoco.xml"
REPORT_COMPONENT="$ROOT/component/target/site/jacoco/jacoco.xml"

if [[ ! -f "$REPORT_CORE" ]]; then
  echo "Run: cd $ROOT && mvn verify -pl api,core,component" >&2
  exit 1
fi

git -C "$ROOT/.." diff "$BASE_REF" --unified=0 -- \
  'org.jrebirth.af/api/src/main/**' \
  'org.jrebirth.af/core/src/main/**' \
  'org.jrebirth.af/component/src/main/**' \
  | rg '^\+[^+]' || true

echo "---"
echo "JaCoCo reports:"
echo "  $REPORT"
echo "  $REPORT_CORE"
echo "  $REPORT_COMPONENT"
echo "(Full line-level intersection requires jaoco XML parsing; extend this script as needed.)"