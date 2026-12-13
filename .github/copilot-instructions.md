# qa-automation-playground – Copilot instructions

Multi-project QA monorepo. Each project lives in its own folder; detect the project from stack markers, never assume.

| Project | Stack marker | Run all | Run one |
|---|---|---|---|
| `selenium-ui-automation` | `pom.xml` + TestNG (`src/test/resources/testng.xml`) | `mvn test` | `mvn test -Dtest=Class#method` |
| `restassured-api-automation` | `pom.xml` + Cucumber features | `mvn test` | `mvn test -Dcucumber.filter.tags="@tag"` or `-Dcucumber.features=<path>` |
| `playwright-api-automation-ts` | `package.json` + `playwright.config.ts` | `npm test` | `npx playwright test <file> -g "<title>"` |
| `playwright-api-automation` | Python scaffold | **leave untouched** | – |

## Conventions
- Config comes from a file/.env with environment-variable override. **Never commit secrets.** CI secrets: `API_USERNAME`/`API_PASSWORD` (API projects), `TEST_USERNAME`/`TEST_PASSWORD`/`MAIL_USERNAME`/`MAIL_PASSWORD` (selenium).
- Keep code simple and readable; short Javadoc/comments only where needed.
- Selenium runs through TestNG (surefire `suiteXmlFiles`); do NOT add `junit-jupiter`.
- `maven-cucumber-reporting` must stay at `5.7.0` (5.8.4 is broken).
- Playwright TS: tests import `{ test, expect }` from `src/fixtures/apiFixtures.ts` (worker-scoped `authToken`); `baseURL` has a trailing slash and service paths are relative with no leading slash.
- Test data: credentials via config, scenario data via Cucumber `Examples`/fixtures, dynamic dates via a date util.
- One CI workflow per project in `.github/workflows` with path filters. Design for 400+ tests (parallel/sharded).
- Build and report output (`target/`, `playwright-report/`, `test-results/`, `node_modules/`) is git-ignored. Selenium reports use Extent (`target/extent-report`).
- Qase sync: Selenium tests that automate a Qase case carry `@TmsLink("QAP-<id>")`. Weekly/manual workflows create a Qase run, POST `target/qase-results.json` (written by `QaseResultListener`) to the Qase bulk API, and complete the run (needs repo secret `QASE_API_TOKEN`).

## Agents (`.github/agents/`) and matching skills (`.github/skills/`)
`test-author`, `manual-testing-agent`, `test-case-designer`, `run-automated-tests`, `failure-analysis`, `flaky-test-doctor`, `test-reviewer`, `test-data-agent`, `framework-scaffolder`, `ci-workflow-engineer`, `repo-hygiene`.

Jira test cases are read with the Atlassian MCP server; Qase test cases (project `QAP`, keys like `QAP-1`) are read with the Qase MCP server (`qase_get` entity `case`, `qase_list`, `qql_search`; config in `.mcp.json`, needs `QASE_API_TOKEN` env var). Use whichever tool the key/URL points to (`app.qase.io` = Qase). UI is explored/executed with the Playwright MCP server. If an MCP server is unavailable, say so and ask the user instead of guessing.
