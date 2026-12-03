#!/bin/sh
# Writes the PUBLIC runtime config consumed by the web app. Only API_BASE_URL (a public URL) is read.
set -eu
OUT="${1:-/usr/share/nginx/html/config.js}"
API_BASE_URL="${API_BASE_URL:-}"
# Keep only characters valid in a URL so the value can't break out of the JS string.
SAFE=$(printf '%s' "$API_BASE_URL" | tr -cd 'A-Za-z0-9:/._~%?&=#@+,;-')
printf 'window.APP_CONFIG = { apiBaseUrl: "%s" };\n' "$SAFE" > "$OUT"
