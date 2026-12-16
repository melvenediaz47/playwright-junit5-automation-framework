# Playwright JUnit 5 Automation Framework

A UI automation framework developed using Java, Playwright, and JUnit 5 following the Page Object Model (POM) design pattern.

## Overview

This project is a UI test automation framework built using Java, Playwright, and JUnit 5.

The framework follows the Page Object Model (POM) design pattern and uses external configuration, test data, and locator files to improve maintainability and scalability.

## Technologies Used

- Java
- Playwright
- JUnit 5
- Maven
- Jackson Databind
- Git
- GitHub

## Framework Structure

```text
playwright-junit5-automation-framework
│
├── README.md
├── .gitignore
├── pom.xml
│
├── src
│   ├── main
│   │   └── java
│   │       ├── pages
│   │       │   └── LoginPage.java
│   │       └── utils
│   │           ├── ConfigReader.java
│   │           ├── LocatorReader.java
│   │           ├── PlaywrightFactory.java
│   │           └── TestDataReader.java
│   │
│   └── test
│       ├── java
│       │   ├── TestCases
│       │   │     ├── BaseTest.java
│       │   │     └── LoginTest.java
│       │   └── utils
│       │       ├── ScreenshotListener.java
│       │       └── ScreenshotUtil.java
│       │ 
│       └── resources
│           ├── allure.properties
│           ├── config.properties
│           ├── locators
│           │   ├── DashboardPage.json
│           │   └── LoginPage.json
│           └── testdata
│               └── LoginData.json
```

## Features Implemented

### Framework Utilities

- ConfigReader
- LocatorReader
- TestDataReader
- PlaywrightFactory

### Test Utilities

- ScreenshotListener
- ScreenshotUtil

### Test Framework

- BaseTest
- Page Object Model
- Externalized Locators
- Externalized Test Data

### Login Test Scenarios

- Valid Login
- Invalid Login
- Invalid Username
- Invalid Password
- Blank Username
- Blank Password
- Blank Username and Password

## Test Data Management

Test data is stored in JSON files.

Example:

```json
{
  "validUser": {
    "username": "Admin",
    "password": "admin123"
  }
}
```

## Locator Management

Element locators are stored in JSON files to separate test logic from UI locators.

Example:

```json
{
  "txtUsername": "//input[@name='username']"
}
```

## How To Run

Run all tests:

```bash
mvn test
```

Run a specific test class:

```bash
mvn -Dtest=LoginTest test
```

## Current Features

✅ Playwright + JUnit 5 Framework
✅ Page Object Model (POM)
✅ JSON-Based Locator Management
✅ JSON-Based Test Data Management
✅ Allure Reporting
✅ Screenshots on Failed Tests

## Future Enhancements

- Test Tags
- API Testing
- GitHub Actions CI/CD
- Parallel Execution
- Video Recording for Test Evidence
- Additional Page Objects and Test Scenarios
- Cross-Browser Execution (Chrome, Firefox, Edge)

## Learning Goals

This project is being continuously enhanced to strengthen my knowledge of:

- Java
- Playwright
- JUnit 5
- Test Automation Framework Design
- API Testing
- CI/CD

## Author

Melvene Diaz

This project is being developed as part of my transition from Manual Testing to Automation Testing using Java and Playwright.