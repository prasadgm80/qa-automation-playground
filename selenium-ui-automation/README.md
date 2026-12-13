# selenium-ui-automation

A simple Maven project for Selenium UI automation using Java, TestNG, Apache POI, and Chrome.

## Requirements

- Java 17 or later
- Maven 3.8 or later
- Google Chrome

Selenium Manager, included with Selenium, resolves the matching ChromeDriver automatically.

## Local credentials

Runtime configuration is loaded from the classpath at `src/main/resources/config/config.properties`. That local file is intentionally ignored by Git; use `config/config.properties.example` as a template. Environment variables override properties: `BROWSER`, `BASE_URL`, `HEADLESS`, `TEST_USERNAME`, and `TEST_PASSWORD`.

Additional tuning knobs (optional, with sensible defaults):

- `explicit.wait.seconds` (default `10`) – how long each action waits for an element before failing.
- `action.retry.count` (default `3`) – how many times a single Selenium action (click, sendKeys, …) is retried before failing. Set to `1` to disable retries.

The configuration file is read once and cached, so all tests share the same values.

## Excel-driven test data

`PurchaseTests` reads data from the classpath resource `testData/testData_ClientDashBoard.xlsx` using a TestNG data provider. The worksheet name must match the test class name (`PurchaseTests`). The first row is a header row; each later row starts with the test method name in column A, followed by that test's arguments in columns B onward. The provider matches the current test method automatically and supports multiple data rows for a test. Blank cells are skipped, so a column used by one test but left empty for another does not shift the remaining values — each test receives exactly the non-empty arguments on its row.

## Run the tests

From the repository root, run:

```bash
mvn -pl selenium-ui-automation test
```

Tests run **in parallel** according to `src/test/resources/testng.xml`
(`parallel="methods"`). Each test gets its own browser session via a `ThreadLocal`
WebDriver, so tests stay isolated. To scale to hundreds of tests, raise
`thread-count` (and `data-provider-thread-count`) in `testng.xml` to match the
machine's capacity.

Drivers are resolved automatically by **Selenium Manager** (built into Selenium),
so no separate driver download or manager is required.

## Reports

An Extent HTML report is written at the end of every `mvn test` run to:

```
selenium-ui-automation/target/extent-report/index.html
```

On failures the report includes a screenshot. A plain-text run log is also written to
`selenium-ui-automation/target/logs/automation.log`.

## Continuous integration

Three workflows live under `.github/workflows/`:

- **`selenium-ui-automation.yml`** – runs on pushes to `main` and on pull requests that touch the module. It only compiles the code (`Compile` job); no tests run.
- **`selenium-ui-automation_ManualJob.yml`** – triggered manually (`workflow_dispatch`) with a **browser** dropdown (chrome by default, or firefox) and an optional **groups** input. Enter comma-separated TestNG group names, for example `dashboardLoadsAfterLogin,completeOrder`; leave it blank to run all tests.
- **`selenium-ui-automation_WeeklyJob.yml`** – runs the `RegressionTests` group on Chrome and Firefox every Sunday at 06:00 UTC / 11:30 IST, and can also be triggered manually with the same group.

All workflows cancel superseded runs, time out after 30 minutes, and run tests only when the `TEST_USERNAME` and `TEST_PASSWORD` secrets are present (otherwise the test step is skipped with a helpful message). Chrome and Firefox are pre-installed on the runner and Selenium Manager resolves the matching drivers automatically, so no driver download step is needed.

### Email reporting

The **manual** and **weekly** workflows upload the Extent report as an artifact, then an `email-report` job emails a pass/fail summary (with the Qase run link) to `prasadgm80@gmail.com`. The Extent report is attached as `extent-report-<browser>.html.txt` because Gmail blocks `.html` files; rename it to `.html` to open it. To enable it, add two repository secrets:

- `MAIL_USERNAME` – the Gmail address used to send mail.
- `MAIL_PASSWORD` – a Gmail **App Password** (not your account password; create one under Google Account → Security → App passwords).

If these secrets are absent, the email step is skipped automatically and the reports remain available as workflow artifacts.
