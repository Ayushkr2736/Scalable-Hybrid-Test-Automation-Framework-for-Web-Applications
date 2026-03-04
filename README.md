# Scalable Hybrid Test Automation Framework using Selenium, TestNG and Maven

## Project Overview
A robust, enterprise‑grade test automation framework built on **Selenium WebDriver**, **TestNG**, and **Maven**. It follows the **Page Object Model** and **Factory** design patterns, supports **fluent** test syntax, data‑driven testing (CSV/JSON), comprehensive logging (Log4j2), and rich HTML reporting (ExtentReports).

## Architecture
- **Core** (`src/main/java/core`)
  - `driver` – WebDriver factory & manager
  - `config` – Configuration loader
  - `utilities` – Helper utilities (e.g., screenshots, JSON/CSV parsers)
- **Pages** (`src/main/java/core/pages`)
  - Page Object classes representing UI screens
- **Tests** (`src/test/java/tests`)
  - TestNG test classes using fluent style
- **Runners** (`src/test/java/runners`)
  - TestNG XML suites for parallel execution

## Tech Stack
- Java 17
- Maven 3.9+
- Selenium 4.x
- TestNG 7.x
- Log4j2 2.13.3
- ExtentReports 5.0.9
- Jackson (JSON/CSV handling)
- WebDriverManager (driver binaries)

## Framework Design Patterns
- **Factory Pattern** – `BrowserFactory` creates appropriate `BrowserManager` based on configuration.
- **Page Object Model** – Encapsulates page elements and actions.
- **Fluent Interface** – Enables chainable method calls for readable tests.
- **Decorator Pattern** – Wrapped WebDriver for logging actions.

## Project Structure
```
src
├── main
│   └── java
│       ├── core
│       │   ├── driver
│       │   ├── config
│       │   └── utilities
│       └── pages
└── test
    └── java
        ├── tests
        └── runners
resources
├── config
│   └── config.properties
├── testdata
│   ├── data.csv
│   └── data.json
└── logs
```

## Running Tests
1. **Install Java 17** and **Maven**.
2. Clone the repository.
3. Configure `src/main/resources/config/config.properties` as needed.
4. Execute:
   ```bash
   mvn clean test
   ```
   Tests will run in parallel based on the `parallel` and `threads` settings.
5. View the ExtentReport at `reports/ExtentReport.html`.

## CI/CD Pipeline
A GitHub Actions workflow (`.github/workflows/ci.yml`) builds the project, runs the TestNG suite, and archives the HTML report and logs.

## Future Enhancements
- **API testing** with RestAssured
- **Mobile automation** using Appium
- **Dockerized execution** for CI scalability
- **Jira integration** for automatic defect creation
- **Selenium Grid** support for distributed testing

---
*This framework is maintained by Ayush (you). Feel free to contribute or customize it for your automation needs.*
