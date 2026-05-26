# Playwright Java - troubleshooting notes

## Symptom

Tests fail before running due to downloading Playwright browsers:

- `Error: Request to https://playwright.azureedge.net/... timed out`

## Fix options

1. Run again later (network fluctuation).
2. Prefer using environment variable / cache so Playwright downloads once and reuses it.
3. Pre-download browsers manually.

In this repo, ensure you run:

- `mvn -q clean test`
- If needed, trigger browser download separately (see README.md).
