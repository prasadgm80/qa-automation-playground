# Playwright API Automation (EventHub) — TypeScript

API automation for the [EventHub API](https://api.eventhub.rahulshettyacademy.com/api/docs/)
using **Playwright Test + TypeScript**. It covers the same services as the REST Assured
module (auth login → JWT, events CRUD) with a simple, scalable structure.

## Layout
```
src/
  config/env.ts            # loads .env + env-var overrides (base URL, credentials, timeout)
  models/types.ts          # typed request/response interfaces
  clients/
    authService.ts         # login() -> JWT token
    eventService.ts        # create / list / get / update / delete events
  utils/dateUtils.ts       # futureDate(daysFromNow) -> ISO date-time
  fixtures/apiFixtures.ts  # custom fixtures; worker-scoped auth token + service objects
  data/events.data.ts      # data-driven event cases (add a row = add a test)
tests/
  auth/auth.spec.ts        # valid / invalid login
  events/events.spec.ts    # create (data-driven), list, full CRUD lifecycle
playwright.config.ts       # baseURL, parallelism, retries, HTML + JUnit reporters
```

## Configuration
Copy the template and fill in credentials of an account already registered on EventHub:
```
cp .env.example .env
```
| Variable          | Description                        |
|-------------------|------------------------------------|
| `BASE_URL`        | API base URL                       |
| `API_USERNAME`    | Login email                        |
| `API_PASSWORD`    | Login password                     |
| `HTTP_TIMEOUT_MS` | Per-request timeout (milliseconds) |

`.env` is git-ignored. In CI the same values come from environment variables /
repository secrets (`API_USERNAME`, `API_PASSWORD`).

## Install & run
```
npm install
npm test                 # run all tests
npm run test:serial      # run with a single worker
npm run typecheck        # TypeScript type checking only
npm run report           # open the last HTML report
```
- HTML report: `playwright-report/` (auto-opens on failure locally).
- JUnit XML: `test-results/junit.xml` (used by CI).

## Token management
Login happens **once per worker**, not once per test. The worker-scoped `authToken`
fixture (`src/fixtures/apiFixtures.ts`) logs in a single time and reuses the token
across every test that worker runs. With N parallel workers a 400-test suite performs
only N logins.

## Scaling to hundreds of tests
- **Parallel by default** (`fullyParallel: true`); worker count is configurable.
- **Data-driven**: add a case to `src/data/events.data.ts` to add a test — no new code.
- **CI sharding**: the workflow splits the suite across shards so large suites run fast.
- **CI retries**: flaky runs retry automatically on CI (`retries: 2`).

## Add a new test
1. Add an `EventCase` to `src/data/events.data.ts` (data-driven), **or**
2. Add a `.spec.ts` under `tests/`, import `{ test, expect }` from
   `src/fixtures/apiFixtures.ts`, and use the `events` / `authService` fixtures.
3. Add a method to a client in `src/clients` if a new endpoint is involved.
