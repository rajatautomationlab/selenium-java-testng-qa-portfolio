# Test strategy

This suite checks the SauceDemo browser journey from login to order confirmation. The smoke group covers three actions that would block a purchase. Regression adds authentication failures, inventory behavior, and checkout validation and arithmetic.

| Case | Risk covered | Suite |
| --- | --- | --- |
| TC_UI_001 | A valid user cannot reach the catalogue | Smoke and regression |
| TC_UI_002 | Invalid credentials are accepted or the expected error is missing | Regression |
| TC_UI_003 | The product catalogue fails to load or shows the wrong item count | Regression |
| TC_UI_004 | Numeric price sorting is incorrect or changes product and price associations | Regression |
| TC_UI_005 | A selected product fails to appear in the cart or the badge count is wrong | Smoke and regression |
| TC_UI_006 | Checkout accepts a missing first name, last name, or postal code | Regression, three independent invocations |
| TC_UI_007 | Item or price changes between cart and checkout, or the subtotal and displayed-tax total are incorrect | Regression |
| TC_UI_008 | Checkout fails to confirm the order or return the user to inventory | Smoke and regression |
| TC_UI_009 | A locked-out user receives the wrong login response | Regression |
| TC_UI_010 | Login accepts missing mandatory credentials or displays incorrect validation messages | Regression, three independent invocations |

The catalogue count and backpack price reflect the public demo's known data. The summary test compares the cart and checkout item data and uses decimal arithmetic to check the subtotal and total against the displayed tax. Scope is browser functional testing. API contracts, independent tax-rate verification, accessibility, and performance are outside this suite.

## Framework design

- [Page objects](../src/main/java/com/rajat/qa/pages) hold locators and browser interactions. Tests own the business assertions. Explicit waits target page state, and `data-test` attributes identify controls and product rows.
- [BaseTest](../src/test/java/com/rajat/qa/base/BaseTest.java) opens and closes a browser per invocation. [DriverFactory](../src/main/java/com/rajat/qa/driver/DriverFactory.java) stores the driver per thread and clears the reference in teardown. Checkout tests prepare their own carts.
- [TestNG suites](../testng.xml) use three workers. The [smoke suite](../testng-smoke.xml) selects the `smoke` and `framework` groups, running three critical UI scenarios and four browser-independent configuration tests during PR validation.
- [GitHub Actions](../.github/workflows/selenium.yml) runs Chrome smoke for pull requests and the full suite in separate Chrome and Firefox jobs for scheduled or manual runs. Each job retains its own results.

## Investigate a failure

1. Open the failed browser job in GitHub Actions. Download its artifact ZIP and open `allure-report/index.html`.
2. Find the case ID and read the assertion and parameters. For `TC_UI_006`, identify which required field that invocation omitted, then compare the screenshot and page URL with the expected checkout validation state.
3. If a failure occurs during test setup, review the captured screenshot and page URL when browser session is available. If browser initialization itself fails, inspect the job log and Surefire output.
4. Reproduce with the affected browser and open a fresh report. For example, on Windows:

   ```powershell
   .\mvnw.cmd "-Dbrowser=firefox" "-Dheadless=true" clean test
   .\mvnw.cmd allure:report
   ```
