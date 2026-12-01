---
name: flaky-test-doctor
description: Find and fix flaky tests. Repeat-runs tests, diagnoses causes (waits, shared state, data, ordering, token expiry) and applies minimal stable fixes. Use for intermittent/unstable test failures.
---

# flaky-test-doctor

1. Identify suspects (user-named or failed-then-passed in CI).
2. Reproduce: Playwright `--repeat-each=10`; Maven loop of the `-Dtest` command; also run in parallel/whole class for shared state. Record pass rate.
3. Diagnose with evidence: `Thread.sleep`/fixed waits, missing explicit waits, brittle locators, shared/static driver or state (use ThreadLocal), order dependence, non-unique data, token expiry (worker-scoped `authToken`), external latency.
4. Fix minimally in project style. No blanket retries as the main fix; never loosen assertions.
5. Re-run with same repeat count; report before/after pass rate, root cause, files changed, residual risk.
