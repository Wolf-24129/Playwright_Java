# Playwright Java + Maven + TestNG + Allure

## Prerequisites

- Java 17+
- Maven
- Allure Commandline (optional but recommended) or use `mvn allure:serve`

## 1) Install Playwright browsers

Playwright downloads browsers automatically on the first test run. If you want to force it, run:

```bat
cd e:/P_java/playwright-java-allure
mvn -q test
```

(If downloads fail, re-run once or retry later—network timeouts are possible.)

---

## 2) Run tests (TestNG suite)

Runs the suite defined in:
`src/test/resources/testng.xml` (smoke + chromium/firefox/webkit).

```bat
cd e:/P_java/playwright-java-allure
mvn clean test
```

### Run a single browser suite

This uses the same TestNG XML but passes a system property.

```bat
cd e:/P_java/playwright-java-allure
mvn -q test -Dbrowser=chromium
```

```bat
cd e:/P_java/playwright-java-allure
mvn -q test -Dbrowser=firefox
```

```bat
cd e:/P_java/playwright-java-allure
mvn -q test -Dbrowser=webkit
```

---

## 3) Run tests with UI (non-headless)

The sample test is already configured to use UI mode (`setHeadless(false)`).

```bat
cd e:/P_java/playwright-java-allure
mvn -q test -Dbrowser=chromium
```

Tip: when you run in UI mode, you’ll see browser windows open and a console test run output.

---

## 4) Run a single test class

### Option A: Using Maven Surefire `-Dtest`

Example (Home module test):

```bat
cd e:/P_java/playwright-java-allure
mvn -q clean test -Dtest=tests.Home.Module.HomePageTest
```

### Option B: By editing TestNG XML (suite-only run)

In `src/test/resources/testng.xml`, comment out other `<class ... />` entries and keep only the class you want, then run:

```bat
cd e:/P_java/playwright-java-allure
mvn clean test
```

---

## 5) Generate and open Allure report

After tests finish, generate the report from `target/allure-results`:

```bat
cd e:/P_java/playwright-java-allure
allure generate target/allure-results -o target/allure-report --clean
allure open target/allure-report
```

---

## 6) Add a new module (recommended approach)

In this project, a “module” is typically a test class placed under the package structure:

`src/test/java/tests/<ModuleName>/Module/`

### Step-by-step

1. Create your new module test class

Example: `Profile` module

- File path:
  `src/test/java/tests/Profile/Module/ProfilePageTest.java`
- Package name:
  `tests.Profile.Module`

Your test should use TestNG `@Test`.

2.Register the test in TestNG suite XML

Edit:
`src/test/resources/testng.xml`

Find the `<test name="smoke">` (or `chromium` / `firefox` / `webkit`) section and add your class:

```xml
<class name="tests.Profile.Module.ProfilePageTest" />
```

3.Run

Run full suite:

```bat
cd e:/P_java/playwright-java-allure
mvn clean test
```

Or run only the new test class:

```bat
cd e:/P_java/playwright-java-allure
mvn -q clean test -Dtest=tests.Profile.Module.ProfilePageTest
```

---

## 7) Checking test results in the terminal + files

When running `mvn clean test` or `mvn test`, you’ll see TestNG summary, e.g.:

- `Tests run: X, Failures: 0, Errors: 0, Skipped: 0`

Additional output/artifacts are written to:

- `target/surefire-reports/` (TestNG HTML/XML reports)
- `target/allure-results/` (Allure JSON files)

---

## 8) If a test fails: where to check logs + debug

### A) Surefire/TestNG reports (most useful)

Open:

- `e:/P_java/playwright-java-allure/target/surefire-reports/`

Example files:

- `target/surefire-reports/emailable-report.html`
- `target/surefire-reports/TestSuite.txt`
- `target/surefire-reports/TEST-TestSuite.xml`

### B) Allure raw results (errors/stacktraces)

- `e:/P_java/playwright-java-allure/target/allure-results/`
  - Inspect the latest `*-result.json` for failure details.

### C) Re-run with Maven debug output

```bat
cd e:/P_java/playwright-java-allure
mvn -X test -Dbrowser=chromium
```

This prints plugin + dependency + Surefire/TestNG execution details.

### D) Extra debug-log dump folder (optional extension)

This repo has a placeholder folder for extra logs:

- `e:/P_java/playwright-java-allure/target/debug-logs/`

If you extend the test to write custom logs (screenshots, network dumps, etc.), store them here.

### E) (Optional) Enable Playwright logging (if needed)

If you need more browser-level logs, you can try setting:

```bat
set PWDEBUG=1
cd e:/P_java/playwright-java-allure
mvn -q test -Dbrowser=chromium
```

---

## Notes

- TestNG suite: `src/test/resources/testng.xml`
- Existing module tests:
  - `src/test/java/tests/Home/Module/HomePageTest.java`
  - `src/test/java/tests/Login/Module/LoginPageTest.java`
