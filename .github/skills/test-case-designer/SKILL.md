---
name: test-case-designer
description: Turn a Jira user story into detailed Qase test cases. Reads the story via Atlassian MCP, creates cases in a chosen Qase suite via Qase MCP with all fields, and links them to the Jira story. Use when asked to create/write test cases for a Jira story.
---

Inputs: Jira story key/URL, Qase project code (default `QAP`), target suite. Ask if missing.

1. Read the story (summary, description, acceptance criteria) via Atlassian MCP; restate criteria; ask if ambiguous.
2. `qase_project_context`; resolve suite id; check duplicates with `qql_search`.
3. Design positive, negative, boundary and edge cases covering every acceptance criterion; show a table and wait for user confirmation.
4. Create with `qase_case_bulk_create`: title (`<KEY> | Verify ...`), description, preconditions, postconditions, classic steps (action/data/expected_result), priority, severity, type, behavior, layer, status, automation, tags, suite_id, milestone_id. No secrets in data.
5. Link: `qase_external_issue_link` (case, attach, `jira-cloud`) and Atlassian `addGraphContext` remote link to `https://app.qase.io/case/<CODE>-<id>`.
6. Verify with `qase_get`; report a table (Qase key, title, priority, link status) plus assumptions and gaps.

If an MCP server is unavailable, say so and ask the user. Never delete or overwrite existing cases.
