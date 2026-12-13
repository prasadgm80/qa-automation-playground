---
name: test-author
description: Convert Jira test cases into automation code. Reads the case via Atlassian MCP, explores the UI via Playwright MCP to find locators, writes and runs tests in the matching project. Use when asked to automate a Jira test case/ticket.
---

# test-author

1. Read the case: Qase (`QAP-n` / app.qase.io) via Qase MCP `qase_get` (entity `case`, code `QAP`); Jira via the Atlassian MCP server (steps, expected results, preconditions); restate as a numbered list.
2. Detect the target project (see `.github/copilot-instructions.md`) and read existing tests/pages/fixtures/config to copy the style.
3. For UI tests, explore the app with Playwright MCP: perform each step, snapshot, and record the most stable locator (role/label/test-id/text → id → name → CSS → XPath last). Never take credentials from Jira text; use config/env.
4. Write code in the project's pattern: Selenium page object using `@FindBy` and `PageFactory.initElements` for fixed elements (use `By` for dynamic locators) + TestNG test (register in `testng.xml` if required); REST Assured `.feature` with `Examples`; Playwright spec importing `test`/`expect` from `src/fixtures/apiFixtures.ts`. Reuse helpers, include the Jira key in the test name/tag, one assertion per expected result.
5. Run the test; fix your own errors; if the app is at fault, report it instead of loosening assertions.
6. Report files changed, locator table, run result, gaps vs. the case. Post to Jira only with user consent.

Never commit secrets or artifacts; keep code simple.
