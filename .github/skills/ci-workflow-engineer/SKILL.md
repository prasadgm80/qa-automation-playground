---
name: ci-workflow-engineer
description: Create or tune GitHub Actions workflows per test project - path filters, caching, sharding, secrets, report publishing and email. Use for any change in .github/workflows.
---

# ci-workflow-engineer

Conventions: one workflow per project with `paths:` filters + `workflow_dispatch` (selenium also has Manual/Weekly jobs); `setup-java`/`setup-node` with caching and `working-directory`; secrets only from GitHub secrets (`API_*`, `TEST_*`, `MAIL_*`) with clear skip when missing; no manual browser/driver downloads (Selenium Manager, `playwright install --with-deps`); upload/publish reports with `if: always()`; email attaches reports with plain content (Gmail blocks suspicious content); for 400+ tests use matrix sharding (`--shard=i/n`) or parallel threads.

Steps: read project + existing workflows → smallest change → validate YAML (`actionlint` or parse) → explain triggers, cron in UTC and IST, required secrets, and how to verify via `workflow_dispatch`.
