# SauceDemo UI Automation

[![Selenium UI tests](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/workflows/selenium.yml/badge.svg?branch=main)](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/workflows/selenium.yml)

Selenium 4 and TestNG portfolio covering login, inventory, cart, and checkout on SauceDemo. The suite uses Java 17, the Maven Wrapper, and three TestNG workers with an independent browser session per invocation.

- **PR smoke** exercises successful login, add-to-cart, and order completion in Chrome.
- **Cross-browser regression** covers ten case IDs and 14 invocations per browser. Mandatory login and checkout fields are validated using data-driven tests.
- **Failure evidence** combines the failed assertion, page URL, and screenshot in Allure. CI retains the HTML report, raw results, and Surefire XML.

[Test strategy and architecture](docs/test-strategy.md) · [Verified Chrome and Firefox run](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/runs/47173724905)

## Run from Maven

Use JDK 17 or newer and a local Chrome installation. The Maven Wrapper downloads the pinned Maven version on first use.

```powershell
.\mvnw.cmd "-Dheadless=true" clean test
.\mvnw.cmd allure:report
```

Run the report command even if a test assertion fails. Open `target/allure-report/index.html` to review results by test case. Start new runs with `clean test` so the report only includes results from that run. Report generation after a clean build downloads the pinned Allure runtime into `target/`.

Failed tests show **Page URL** and **Browser screenshot** under their steps in Allure. The original files are also available under `target/failure-artifacts/`. Surefire XML reports are in `target/surefire-reports/`.

Use `./mvnw` on macOS or Linux. Add `-Psmoke` to run only the smoke group, or add `-Dbrowser=firefox` to run locally with Firefox installed.

Settings resolve in order from JVM properties, environment variables, then [config.properties](src/main/resources/config.properties).

| JVM property | Environment variable | Default |
| --- | --- | --- |
| `base.url` | `BASE_URL` | `https://www.saucedemo.com` |
| `browser` | `BROWSER` | `chrome` |
| `headless` | `HEADLESS` | `false` |
| `timeout.seconds` | `TIMEOUT_SECONDS` | `10` |

### Configuration validation

The framework validates boolean and integer configuration values
and reports descriptive errors for invalid settings.

Run the four browser-independent configuration tests:

```powershell
.\mvnw.cmd "-Dtest=ConfigReaderTest" test
```

The full regression suite includes 14 UI invocations and
4 framework configuration tests.

## GitHub Actions

Pull requests to `main` run three smoke scenarios in headless Chrome. The full suite runs in headless Chrome and Firefox every day at 21:17 UTC and can also be triggered from the **Selenium UI tests** workflow in GitHub Actions.

Open a workflow run and download the browser-specific ZIP under **Artifacts**. Extract it and open `allure-report/index.html`. The ZIP also includes Surefire results and any captured failure evidence. Artifacts are retained for 14 days.
