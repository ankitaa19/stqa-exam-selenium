# FitForge Selenium Automation

Selenium + Java + TestNG + Maven framework for the local FitForge React application.

The suite uses real browser UI automation only. It does not use API shortcuts, Robot class, demo sites, or Supabase.

## Target App

The framework auto-detects the running frontend from common local Vite ports, including:

- `http://127.0.0.1:5173`
- `http://127.0.0.1:8080`
- `http://localhost:5173`
- `http://localhost:8080`
- `http://localhost:3000`

The backend API health check is detected separately from `/api/health`.

## Structure

```text
selenium_fit_forge/
├── src/main/java/pages/
│   ├── LoginPage.java
│   ├── DashboardPage.java
│   ├── SidebarPage.java
│   ├── ProfilePage.java
│   └── ReminderPage.java
├── src/main/java/utils/
│   ├── TestConfig.java
│   ├── WaitHelper.java
│   ├── DriverFactory.java
│   ├── ExtentReportManager.java
│   ├── ExcelUtils.java
│   └── Log.java
├── src/main/resources/log4j2.xml
├── src/test/java/tests/
│   ├── BaseTest.java
│   ├── LoginTest.java
│   ├── GoalChangeTest.java
│   ├── ReminderTest.java
│   └── EndToEndFlowTest.java
├── reports/
├── screenshots/
├── testdata/TestData.xlsx
├── pom.xml
└── testng.xml
```

## Test Cases

`testng.xml` runs exactly three TestNG test methods:

1. `LoginTest.loginFlow`
2. `GoalChangeTest.changeGoalFromUserProfile`
3. `ReminderTest.setReminderAndLogout`

## Run

Start FitForge backend and frontend first, then run:

```bash
cd "/Users/ankitalokhande/Desktop/Fit-Forge- copy/selenium_fit_forge"
mvn test
```

Optional headless run:

```bash
mvn test -Dheadless=true
```

Useful overrides:

```bash
mvn test -DbaseUrl=http://127.0.0.1:8080
mvn test -DapiBaseUrl=http://localhost:3000/api
mvn test -Dbrowser=CHROME
```

## Outputs

- Extent HTML reports are written to `reports/`
- Success and failure screenshots are written to `screenshots/`
- Logs are written through Log4j
