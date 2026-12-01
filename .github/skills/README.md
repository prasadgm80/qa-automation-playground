# QA skills and agents

Each skill (`.github/skills/<name>/SKILL.md`) has a matching custom agent (`.github/agents/<name>.agent.md`).

| Name | Use it to |
|---|---|
| test-author | Automate a Jira test case (Atlassian MCP + Playwright MCP) |
| manual-testing-agent | Execute a Jira test case manually in the browser |
| run-automated-tests | Run chosen tests locally and get results |
| failure-analysis | Triage a failed GitHub Actions job, rerun locally, get Excel report |
| flaky-test-doctor | Stabilize flaky tests |
| test-reviewer | Review test code / PRs |
| test-data-agent | Manage config, Examples and dynamic test data |
| framework-scaffolder | Create a new test project |
| ci-workflow-engineer | Create/tune GitHub Actions workflows |
| repo-hygiene | Audit secrets, artifacts, structure |

Example prompts: "Use test-author to automate PROJ-123 in playwright-api-automation-ts", "Run failure-analysis on <run URL> against staging".
Requires the Playwright and Atlassian MCP servers for the Jira/browser agents.
