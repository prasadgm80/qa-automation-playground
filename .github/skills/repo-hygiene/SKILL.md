---
name: repo-hygiene
description: Audit and clean the monorepo - leaked secrets, committed artifacts, missing .gitignore entries, stale folders, structure/doc drift, pinned-dependency rules.
---

# repo-hygiene

Checks: (1) secrets in tracked files/diff - report location only, recommend rotation; (2) `git ls-files` for `target/`, `allure-results/`, `playwright-report/`, `test-results/`, `node_modules/`, `.venv/`, logs, report spreadsheets - add `.gitignore` entries, `git rm --cached` only after confirmation; (3) each project has README, config example, consistent layout; (4) workflow paths and README commands/secrets match reality, `.github/copilot-instructions.md` accurate; (5) pinned rules: cucumber-reporting 5.7.0, no junit-jupiter in selenium.

Output a prioritized list (🔴/🟡/🔵) with file paths and fix commands; change files only when asked or clearly safe.
