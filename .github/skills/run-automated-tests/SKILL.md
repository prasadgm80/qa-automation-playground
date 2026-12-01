---
name: run-automated-tests
description: Run specified automated tests locally (Selenium/TestNG, REST Assured/Cucumber, Playwright TS) and report results. Use when the user says run/execute a test, class, feature, tag, spec or all tests.
---

# run-automated-tests

Commands (run from the project folder, PowerShell, no `&&`):
- `selenium-ui-automation`: `mvn test` or `mvn test -Dtest=Class#method`
- `restassured-api-automation`: `mvn test -Dcucumber.filter.tags="@tag"` or `-Dcucumber.features=src/test/resources/features/<file>.feature`
- `playwright-api-automation-ts`: `npx playwright test <file> -g "<title>"` (`npm ci` only if `node_modules` missing)

Steps: resolve project (ask if ambiguous) → check prerequisites and credentials in config/.env/env vars (name missing keys, never print values) → run → report command, passed/failed/skipped, duration, first error line per failure, and report paths (`target/surefire-reports`, `target/cucumber-reports`, `playwright-report`, `allure-results`).

Do not modify tests; on failures suggest `failure-analysis` or `flaky-test-doctor`.
