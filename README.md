# Unified Test Automation Framework (Selenium + Appium + RestAssured)

A production-grade, unified Java test automation framework showcasing **Web UI (Selenium 4)**, **Mobile Web / Native (Appium 9)**, and **REST API (RestAssured 5)** automation against a single public e-commerce target ([AutomationExercise](https://automationexercise.com)).

## Architecture

```mermaid
flowchart TB
    TestNG["TestNG Suites (Web / Mobile / API)"]
    TestNG --> Web["Selenium WebDriver Tests"]
    TestNG --> Mobile["Appium Mobile Tests"]
    TestNG --> API["RestAssured API Tests"]

    Web --> POM["Shared Page Objects (POM)"]
    Mobile --> POM
    POM --> DM["ThreadLocal DriverManager"]
    DM --> WDF["WebDriverFactory (Chrome / Firefox / Edge)"]
    DM --> MDF["MobileDriverFactory (Android / iOS)"]

    API --> Client["StoreApiClient + POJOs (Jackson)"]
    TestNG --> Listener["TestListener (Allure Screenshots + Log4j2)"]
```

## Key Highlights

- **Single Unified Framework**: Shared `ConfigManager`, `DriverManager` (`ThreadLocal<WebDriver>`), `TestListener`, and `Allure` reporting across Web, Mobile, and API layers.
- **Cross-Browser & Headless Web**: Selenium 4 with Selenium Manager supporting Chrome, Firefox, and Edge (`-Dbrowser=chrome -Dheadless=true`).
- **Mobile Web & Native App Ready**: Appium `UiAutomator2Options` and `XCUITestOptions` supporting Mobile Web (Chrome/Safari) out of the box and native `.apk`/`.ipa` via `config.properties`.
- **Typed REST API Layer**: RestAssured + Jackson POJO deserialization + full CRUD user lifecycle (`createAccount` -> `verifyLogin` -> `getUserDetailByEmail` -> `deleteAccount`) with `AllureRestAssured` request/response attachments.
- **CI/CD Ready**: GitHub Actions workflow (`.github/workflows/ci.yml`) running API + Headless Chrome suites and publishing Allure reports as build artifacts.

## Prerequisites

- **Java 21+**
- **Maven 3.9+**
- **Chrome / Firefox / Edge** (for Web tests — drivers managed automatically by Selenium Manager)
- **Appium Server 2.x + Android Emulator / iOS Simulator** (for Mobile tests)

## Running Tests

### 1. Run REST API Suite (Default)
```bash
mvn test
```

### 2. Run Selenium Web Suite
```bash
# Default Chrome
mvn test -DsuiteXmlFile=src/test/resources/suites/web-suite.xml

# Headless Firefox
mvn test -DsuiteXmlFile=src/test/resources/suites/web-suite.xml -Dbrowser=firefox -Dheadless=true
```

### 3. Run Appium Mobile Web Suite
Start Appium server (`appium`) and an Android emulator/iOS simulator, then run:
```bash
mvn test -DsuiteXmlFile=src/test/resources/suites/mobile-suite.xml -Dmobile.platform=android
```

### 4. Generate & View Allure Report
```bash
mvn allure:serve
```

## Project Structure

```text
src/
├── main/
│   ├── java/com/automation/framework/
│   │   ├── api/          # RestAssured RequestSpec & StoreApiClient
│   │   ├── config/       # ConfigManager (properties + -D overrides)
│   │   ├── drivers/      # ThreadLocal DriverManager, WebDriverFactory, MobileDriverFactory
│   │   ├── listeners/    # TestNG ITestListener + Allure failure screenshots
│   │   ├── models/       # Jackson POJOs for API responses
│   │   ├── pages/        # Shared Web & Mobile Web Page Objects
│   │   └── utils/        # Explicit waits & TestDataFactory
│   └── resources/        # config.properties & log4j2.xml
└── test/
    ├── java/com/automation/tests/
    │   ├── api/          # ProductsApiTest, UserAccountApiTest
    │   ├── base/         # BaseWebTest, BaseMobileTest, BaseApiTest
    │   ├── mobile/       # MobileStoreTest (Appium)
    │   └── web/          # Home, Auth, Search & Cart tests (Selenium)
    └── resources/suites/ # TestNG XML suite definitions
```
