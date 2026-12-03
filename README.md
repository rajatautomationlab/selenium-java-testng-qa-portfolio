# SauceDemo UI Automation

Selenium 4 and TestNG portfolio covering login, inventory, cart, and checkout. The suite runs independent browser sessions with three TestNG workers.

## Run from Maven

Use JDK 17 or newer, Maven, and a local Chrome installation.

```powershell
mvn "-Dheadless=true" clean test
mvn allure:report
```

Run the report command even if a test assertion fails. Open `target/allure-report/index.html` to review results by test case. Start new runs with `clean test` so the report only includes results from that run. Report generation after a clean build downloads the pinned Allure runtime into `target/`.

Failed tests show **Page URL** and **Browser screenshot** under their steps in Allure. The original files are also available under `target/failure-artifacts/`. Surefire XML reports are in `target/surefire-reports/`.
