# SauceDemo Test Suite

Production-ready BDD UI test suite for [SauceDemo](https://www.saucedemo.com),
implementing **Feature 8 – Login Functionality** and **Feature 9 – Inventory & Cart**
plus a full end-to-end happy-path smoke flow.

---

## Tech Stack

| Concern | Choice |
|---|---|
| Language | Java 17 |
| Browser Automation | Selenium WebDriver 4 |
| Driver Management | WebDriverManager (auto-downloads chromedriver) |
| BDD Framework | Cucumber 7 (Gherkin) |
| Test Runner | TestNG 7 (headless = true by default) |
| Assertions | AssertJ (fluent, readable) |
| Logging | SLF4J + Logback |
| Build | Maven 3.9+ |

---

## Project Structure

```
saucedemo-tests/
├── pom.xml                          # All dependencies & Surefire config
├── testng.xml                       # Suite definition (3 test sets)
│
└── src/test/
    ├── java/com/saucedemo/
    │   ├── pages/                   # Page Object Model
    │   │   ├── BasePage.java        # Shared driver + wait helpers
    │   │   ├── LoginPage.java       # PO: login screen
    │   │   ├── InventoryPage.java   # PO: product listing
    │   │   ├── CartPage.java        # PO: shopping cart
    │   │   └── CheckoutPage.java    # PO: checkout steps + confirmation
    │   │
    │   ├── steps/                   # Cucumber step definitions (glue)
    │   │   ├── LoginSteps.java
    │   │   ├── InventoryCartSteps.java
    │   │   └── CheckoutSteps.java
    │   │
    │   ├── hooks/
    │   │   └── Hooks.java           # @Before / @After – screenshot on failure
    │   │
    │   ├── runners/
    │   │   ├── LoginTestRunner.java
    │   │   ├── InventoryCartTestRunner.java
    │   │   └── SmokeTestRunner.java
    │   │
    │   └── utils/
    │       ├── DriverManager.java   # Thread-safe WebDriver factory
    │       ├── WaitHelper.java      # Explicit-wait helpers (no Thread.sleep)
    │       ├── ScreenshotUtil.java  # PNG + HTML dump on failure
    │       └── TestConfig.java      # URLs, credentials, expected messages
    │
    └── resources/
        ├── features/
        │   ├── login.feature        # Feature 8 – Login Functionality
        │   ├── inventory_cart.feature # Feature 9 – Inventory & Cart
        │   └── smoke.feature        # Full happy-path E2E smoke
        ├── logback-test.xml
        └── cucumber.properties
```

---

## Design Decisions

### Page Object Model
Every screen is a self-contained class extending `BasePage`.
- **Locator strategy priority:** `data-test` attributes → `id` → CSS selector.
  These survive CSS refactors and are the selectors SauceDemo's maintainers
  intend for automation.
- Page methods return `this` (or the next page) for fluent chaining.

### Explicit Waits Only
`WaitHelper` wraps `WebDriverWait` + `ExpectedConditions`. Implicit waits
are disabled at driver init (`implicitlyWait(0)`). No `Thread.sleep` anywhere.

### Failure Evidence
`Hooks.tearDown` fires on every failed scenario:
1. Captures a **PNG screenshot** via `TakesScreenshot`.
2. Writes a **full HTML dump** of the page source.
3. Attaches the screenshot bytes to the **Cucumber HTML report**.
4. Logs absolute file paths to the console and the rolling log file.

Files land under `screenshots/` in the working directory with a timestamp suffix.

### Thread Safety
`DriverManager` uses a `ThreadLocal<WebDriver>` so parallel test runs
(enabled in `testng.xml` with `parallel="methods"`) each get their own browser.

---

## Prerequisites

| Tool | Minimum version |
|---|---|
| JDK | 17 |
| Maven | 3.9 |
| Google Chrome | latest stable |
| Internet access | required (WebDriverManager downloads chromedriver on first run) |

---

## Running the Tests

### Full suite (headless, default)
```bash
mvn clean test
```

### Headed (visible browser – useful for local debugging)
```bash
mvn clean test -Dheadless=false
```

### Specific tag only
```bash
# Smoke only
mvn clean test -Dcucumber.filter.tags="@smoke"

# Happy-path only
mvn clean test -Dcucumber.filter.tags="@happy-path"

# Negative / error scenarios
mvn clean test -Dcucumber.filter.tags="@negative"

# Feature 8 – Login
mvn clean test -Dcucumber.filter.tags="@login"

# Feature 9 – Inventory & Cart
mvn clean test -Dcucumber.filter.tags="@inventory or @cart"
```

### Run a single runner class directly (TestNG)
```bash
mvn clean test -Dtest=SmokeTestRunner
```

---

## Reports

After each run, HTML reports are generated under `target/cucumber-reports/`:

| Report | Path |
|---|---|
| Login | `target/cucumber-reports/login/report.html` |
| Inventory & Cart | `target/cucumber-reports/inventory-cart/report.html` |
| Smoke E2E | `target/cucumber-reports/smoke/report.html` |

Failure artefacts:
- **Screenshots:** `screenshots/<scenario-name>_<timestamp>.png`
- **HTML dumps:** `screenshots/<scenario-name>_<timestamp>.html`
- **Log file:** `target/logs/test-run.log`

---

## CI / CD Integration (GitHub Actions example)

```yaml
name: SauceDemo UI Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - name: Set up JDK 17
        uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Run tests (headless)
        run: mvn clean test -Dheadless=true

      - name: Upload failure screenshots
        if: failure()
        uses: actions/upload-artifact@v4
        with:
          name: failure-screenshots
          path: screenshots/

      - name: Upload Cucumber reports
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: cucumber-reports
          path: target/cucumber-reports/
```

---

## Credentials Reference

| User | Username | Password |
|---|---|---|
| Standard | `standard_user` | `secret_sauce` |
| Locked | `locked_out_user` | `secret_sauce` |
| Invalid | `invalid_user` | `wrong_password` |

All constants are defined in `TestConfig.java` and can be overridden via
system properties without touching code.
