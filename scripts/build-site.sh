#!/usr/bin/env bash
# Builds the GitHub Pages site into build/site.
#   ./scripts/build-site.sh          build once (strict: fails on broken links)
#   ./scripts/build-site.sh serve    live preview at http://127.0.0.1:8000
set -euo pipefail
export NO_MKDOCS_2_WARNING=1
cd "$(dirname "$0")/.."

# Top-level guide pages (kept at the repo root so they render on GitHub too).
PAGES=(index.md bar.md focus.md framework.md complexity.md roadmap.md tracker.md)
# Section directories.
DIRS=(java sheet patterns advanced ai playbook)

rm -rf build/docs
mkdir -p build/docs
cp "${PAGES[@]}" build/docs/
cp -r "${DIRS[@]}" build/docs/
cp -r docs-theme/. build/docs/   # site-only assets (stylesheets)

if [[ "${1:-}" == "serve" ]]; then
  # Re-copy on change is not automatic; rerun the script after editing files.
  mkdocs serve
else
  mkdocs build --strict
fi
