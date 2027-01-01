# SauceDemo UI Automation

[![Selenium UI tests](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/workflows/selenium.yml/badge.svg?branch=main)](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/workflows/selenium.yml)

Selenium 4.55.0 and TestNG portfolio covering login, inventory, cart, and checkout on SauceDemo. The suite uses Java 17, the Maven Wrapper, and three TestNG workers with an independent browser session per UI test invocation.

- **PR quality gate** executes three critical UI smoke scenarios in Chrome and four browser-independent configuration tests.
- **Cross-browser regression** covers ten UI case IDs, 14 UI invocations and four framework configuration tests per browser job.
- **Failure evidence** captures screenshots and page URLs for failed test methods and setup failures when a browser session is available. CI retains the Allure HTML report, raw results and Surefire XML.

[Test strategy and architecture](docs/test-strategy.md) · [Verified Chrome and Firefox run](https://github.com/rajatautomationlab/selenium-java-testng-qa-portfolio/actions/runs/47173724905)

## Run from Maven

Use JDK 17 or newer and a local installation of Chrome or Firefox. Chrome is the default browser. The Maven Wrapper downloads the pinned Maven version on first use.

### Browser compatibility

Browser drivers are managed automatically through Selenium Manager. No machine-specific driver paths or browser versions are hardcoded.

The Selenium dependency version is centrally managed in `pom.xml`. Browser updates may require periodic Selenium dependency upgrades to maintain CDP compatibility.

```powershell
.\mvnw.cmd "-Dheadless=true" clean test
.\mvnw.cmd allure:report
```

Run the report command even if a test assertion fails. Open `target/allure-report/index.html` to review results by test case. Start new runs with `clean test` so the report only includes results from that run. Report generation after a clean build downloads the pinned Allure runtime into `target/`.

Failed tests show **Page URL** and **Browser screenshot** under their steps in Allure. The original files are also available under `target/failure-artifacts/`. Surefire XML reports are in `target/surefire-reports/`.

Use `./mvnw` on macOS or Linux. Add `-Psmoke` to run the smoke and framework groups, or add `-Dbrowser=firefox` to run locally with Firefox installed.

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

Pull requests to `main` run three smoke scenarios in headless Chrome and four browser-independent configuration tests. The full suite runs in headless Chrome and Firefox every day at 21:17 UTC and can also be triggered from the **Selenium UI tests** workflow in GitHub Actions.

Open a workflow run and download the browser-specific ZIP under **Artifacts**. Extract it and open `allure-report/index.html`. The ZIP also includes Surefire results and any captured failure evidence. Artifacts are retained for 14 days.
