---
name: test-reviewer
description: Read-only review of automation code/PRs for assertion quality, locator and wait stability, data/secrets handling, structure and 400+ test scalability. Use when asked to review tests or a PR.
---

# test-reviewer

Scope: a PR (GitHub MCP diff), a path, or current changes (`git diff`). Do not edit files.

Check: meaningful assertions (not just status 200) · no fixed sleeps, robust locators, independent tests, thread-safe state · no hard-coded secrets/dates, config via file+env, data in `Examples`/fixtures · reuse of page objects/clients, clear naming · parallel-safe, login/token once per worker · repo rules (TestNG not JUnit in selenium, cucumber-reporting 5.7.0, no committed artifacts).

Output findings by severity (🔴 must fix, 🟡 should fix, 🔵 nit) with `file:line`, reason and suggested fix; end with a verdict (approve / changes requested).
