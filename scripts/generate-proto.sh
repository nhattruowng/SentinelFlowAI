#!/usr/bin/env sh
set -eu

REPO_ROOT=$(CDPATH= cd -- "$(dirname "$0")/.." && pwd)
GEN_ROOT="$REPO_ROOT/gen"

if [ "${1:-}" = "--clean" ]; then
  rm -rf "$GEN_ROOT"
fi

mkdir -p "$GEN_ROOT/go" "$GEN_ROOT/java" "$GEN_ROOT/csharp" "$GEN_ROOT/python"

if command -v buf >/dev/null 2>&1; then
  echo "Using local buf CLI..."
  cd "$REPO_ROOT"
  exec buf generate
fi

if command -v go >/dev/null 2>&1; then
  GO_BUF="$(go env GOPATH 2>/dev/null)/bin/buf"
  if [ -x "$GO_BUF" ]; then
    echo "Using buf from GOPATH/bin..."
    cd "$REPO_ROOT"
    exec "$GO_BUF" generate
  fi
fi

if ! command -v docker >/dev/null 2>&1; then
  echo "Neither 'buf' nor 'docker' was found. Install one of them first." >&2
  exit 1
fi

echo "Using Dockerized buf CLI..."
exec docker run --rm \
  -v "$REPO_ROOT:/workspace" \
  -w /workspace \
  bufbuild/buf:1.50.0 \
  generate
