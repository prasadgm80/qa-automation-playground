---
name: framework-scaffolder
description: Scaffold a new automation project in this monorepo (Selenium+TestNG, REST Assured+Cucumber, Playwright TS/JS) mirroring existing conventions, with config, reporting, CI workflow and README.
---

# framework-scaffolder

1. Ask only what is unknown: project name, stack, app/API under test, scale.
2. Mirror the closest existing project's layout, naming, config loading and reporting. Do not touch other projects (leave `playwright-api-automation` Python alone).
3. Create: build file, config with env override + `*.example`, base classes/fixtures (auth once per worker/thread), one passing sample test, parallel settings, reporting (Allure / Cucumber 5.7.0 / Playwright HTML), `.gitignore` entries, README (setup, run, secrets).
4. Add one workflow `.github/workflows/<project>.yml` with path filters.
5. Install, run the sample test, report structure, commands and secrets to configure.
