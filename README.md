# SauceDemo UI Automation

Selenium 4 and TestNG portfolio covering login, inventory, cart, and checkout. The suite runs independent browser sessions with three TestNG workers.

## Run from Maven

Use JDK 17 or newer and a local Chrome installation. The Maven Wrapper downloads the pinned Maven version on first use.

```powershell
.\mvnw.cmd "-Dheadless=true" clean test
.\mvnw.cmd allure:report
```

Run the report command even if a test assertion fails. Open `target/allure-report/index.html` to review results by test case. Start new runs with `clean test` so the report only includes results from that run. Report generation after a clean build downloads the pinned Allure runtime into `target/`.

Failed tests show **Page URL** and **Browser screenshot** under their steps in Allure. The original files are also available under `target/failure-artifacts/`. Surefire XML reports are in `target/surefire-reports/`.

Use `./mvnw` on macOS or Linux. Add `-Psmoke` to run only the smoke group, or add `-Dbrowser=firefox` to run locally with Firefox installed.

## GitHub Actions

Pull requests to `main` run three smoke scenarios in headless Chrome. The full suite runs in headless Chrome and Firefox every day at 21:17 UTC and can also be triggered from the **Selenium UI tests** workflow in GitHub Actions.

Open a workflow run and download the browser-specific ZIP under **Artifacts**. Extract it and open `allure-report/index.html`. The ZIP also includes Surefire results and any captured failure evidence. Artifacts are retained for 14 days.
