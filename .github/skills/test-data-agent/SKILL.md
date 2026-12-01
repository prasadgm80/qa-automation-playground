---
name: test-data-agent
description: Implement test data handling - credentials via config/.env with env override, scenario data via Cucumber Examples/DataProviders/fixtures, dynamic date and unique-value utilities. Use when removing hard-coded data or adding data utils.
---

# test-data-agent

Repo rules: credentials/environment → config or `.env` (real file git-ignored, `*.example` committed, env vars override, CI secrets); scenario data → Cucumber `Examples`, TestNG `@DataProvider` or Playwright fixtures/JSON (no dummy-data factories); dynamic values (future dates, unique emails/ids) → small util classes.

Steps: detect project and existing data/config/utils → list hard-coded data/secrets and where each belongs → implement minimal changes in project style and update call sites → verify real config is ignored (`git check-ignore`), run affected tests → report moves and keys to set locally/as GitHub secrets.
