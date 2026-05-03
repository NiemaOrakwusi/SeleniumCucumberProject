# Dynamgenix UI Automation

Automation suite for the public marketing site at [https://dynamgenix.com](https://dynamgenix.com). It validates core homepage content, navigation, footers, contact pathways, and responsive behavior using Selenium, Cucumber (Gherkin), TestNG, and the Page Object Model.

## Tech stack

- Java 17+
- Maven
- Selenium WebDriver 4.x with WebDriverManager
- Cucumber (Gherkin) + TestNG (`AbstractTestNGCucumberTests`)
- Allure (`allure-cucumber7-jvm`)
- ExtentReports (Spark HTML under `target/extent-report.html`)

## Folder structure

```
pom.xml
testng.xml
README.md
src/main/java/               (reserved for any shared non-test code)
src/test/java/
  core/                      BasePage, ConfigReader, DriverFactory, TestContext
  pages/                     HomePage, HeaderComponent, FooterComponent, NavigationMenu,
                             ServicesSection, ContactSection
  utils/                     WaitUtils, ElementUtils, ScreenshotUtils,
                             ExtentReportManager, AllureAttachmentHelper
  hooks/                     Cucumber hooks (driver lifecycle, reporting)
  runners/                   TestNG + Cucumber TestRunner
  stepdefinitions/           Step definitions
src/test/resources/
  config/config.properties   Execution toggles
  features/                  `.feature` files
  allure.properties
```

## Setup

1. Install JDK 17+, Maven, and Allure command-line (`npm i -g allure-commandline` or [Allure releases](https://github.com/allure-framework/allure2/releases)).
2. Chrome (and optionally Edge) installed locally.
3. Clone or open this project in IntelliJ as a Maven project.
4. **IntelliJ**: mark `src/test/java` as Tests (should happen automatically). Run `TestRunner` with TestNG, or use Maven as below.

### Configuration (`src/test/resources/config/config.properties`)

| Key | Purpose |
| --- | --- |
| `baseUrl` | Starting URL (default `https://dynamgenix.com`) |
| `browser` | `chrome` or `edge` |
| `executionMode` | `desktop` or `mobile` (Chrome / Edge mobile emulation) |
| `mobileDeviceName` | DevTools preset, e.g. `iPhone 14 Pro` |
| `headless` | `true` / `false` |
| `implicitWait` | Selenium implicit wait seconds (default `0`) |
| `explicitWait` | `WebDriverWait` seconds |
| `screenshotOnFailure` | Attach PNG on failed scenarios |

System properties override file values, e.g. `-Dbrowser=edge`, `-DexecutionMode=mobile`, `-Dheadless=true`.

## Run tests

```bash
mvn clean test
```

```bash
mvn test -Dbrowser=chrome
```

```bash
mvn test -Dbrowser=edge -DexecutionMode=desktop
```

### Mobile emulation

```bash
mvn test -DexecutionMode=mobile -DmobileDeviceName="iPhone 14 Pro"
```

Mobile scenarios that only apply to narrow viewports skip non-intrusive checks on desktop and log that in Extent.

### Tags (smoke / regression)

Feature files use `@smoke` and `@regression`. Filter from Maven:

```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

```bash
mvn test -Dcucumber.filter.tags="@regression"
```

Combine with browser/mode:

```bash
mvn test -Dcucumber.filter.tags="@smoke" -DexecutionMode=mobile
```

## Reports

### Allure

Results are written to `target/allure-results` during the run. View the report locally:

```bash
allure serve target/allure-results
```

Failed steps include PNG attachments where `screenshotOnFailure=true`.

### Extent

Open `target/extent-report.html` in a browser after the suite finishes. Failed scenarios embed a base64 screenshot when capture succeeds.

## Maintainability and scale

- **Page objects** centralize locators; adjust selectors in one place when the marketing site changes.
- **Config-driven** runs avoid code edits for browser, headless, and viewport mode.
- **Explicit waits** (`WaitUtils`) reduce flakiness; avoid `Thread.sleep`.
- **Assertions** include URL and title context to simplify triage when the DOM changes.
- **New coverage**: add a feature under `features/`, bind steps in `stepdefinitions`, and extend or add page objects under `pages/` rather than duplicating Selenium calls in steps.

If an element changes, tests fail with actionable messages and artifacts (Allure/Extent) instead of opaque driver errors wherever possible.

## Notes

- First run may download drivers via WebDriverManager; corporate proxies may need extra JVM trust configuration.
- For strictly headless CI, set `headless=true` and ensure the JVM has access to install or cache browsers/drivers.
