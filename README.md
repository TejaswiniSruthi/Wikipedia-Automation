# Wikipedia Website Automation using Selenium

A Java-based Selenium automation project that performs functional testing on the Wikipedia website. The project automates common user interactions such as searching articles, validating page navigation, verifying page content, and interacting with the website menu using Selenium WebDriver.

---

## Features

- Launches the Wikipedia homepage
- Validates the homepage URL and title
- Verifies the homepage header and footer links
- Searches for Apple and validates its founders
- Searches for Microsoft and navigates to Bill Gates' page
- Opens the About Wikipedia page through the navigation menu

---

## Tech Stack

- Java
- Selenium WebDriver
- Selenium Grid (RemoteWebDriver)
- Gradle
- Chrome Browser

---

## Project Structure

```
src
└── main
    └── java
        └── apTests
            ├── App.java
            └── TestCases.java
```

Other important files:

```
build.gradle
gradlew
gradle/
assessment/
selenium-run.sh
run_assessment.sh
```

---

## Test Cases

### Test Case 1 – Homepage Validation

- Launches Wikipedia
- Retrieves the current URL
- Retrieves the page title
- Prints both values to the console

---

### Test Case 2 – Header and Footer Validation

- Opens Wikipedia
- Reads the homepage header
- Scrolls to the footer
- Verifies the presence of:
  - Terms of Use
  - Privacy Policy

---

### Test Case 3 – Apple Search

- Searches for **Apple**
- Opens the **Apple Inc.** article
- Retrieves the list of founders
- Verifies that **Steve Jobs** is one of the founders

---

### Test Case 4 – Microsoft Search

- Searches for **Microsoft**
- Opens the Microsoft article
- Verifies that **Bill Gates** is listed as a founder
- Navigates to the Bill Gates article
- Confirms successful navigation

---

### Test Case 5 – About Wikipedia Navigation

- Opens the Wikipedia homepage
- Opens the navigation menu
- Navigates to the **About Wikipedia** page
- Validates successful navigation using the URL

---

## Prerequisites

Before running the project, ensure the following are installed:

- Java 8 or above
- Gradle
- Google Chrome
- Selenium Grid

The project connects to:

```
http://localhost:8082/wd/hub
```

Make sure the Selenium Grid server is running before executing the tests.

---

## Installation

Clone the repository:

```bash
git clone https://github.com/<your-username>/Wikipedia-Automation-Using-Selenium.git
```

Navigate to the project directory:

```bash
cd Wikipedia-Automation-Using-Selenium
```

---

## Running the Project

Execute using Gradle:

```bash
./gradlew run
```

or on Windows:

```bash
gradlew.bat run
```

---

## Test Execution Flow

```
Launch Browser
        │
        ▼
Open Wikipedia Homepage
        │
        ▼
Validate Homepage
        │
        ▼
Validate Header & Footer
        │
        ▼
Search Apple
        │
        ▼
Validate Steve Jobs
        │
        ▼
Search Microsoft
        │
        ▼
Navigate to Bill Gates
        │
        ▼
Open About Wikipedia
        │
        ▼
Close Browser
```

---

## Learning Outcomes

This project demonstrates:

- Selenium WebDriver fundamentals
- Remote browser execution using Selenium Grid
- Browser navigation
- XPath, CSS Selector, ID and ClassName locators
- Keyboard interactions using Selenium Keys
- Working with dynamic search suggestions
- Validating page content
- Automating real-world web scenarios

---

## Future Improvements

- Replace `Thread.sleep()` with Explicit Waits
- Integrate TestNG or JUnit for assertions
- Implement the Page Object Model (POM)
- Add HTML reports using Extent Reports
- Capture screenshots for failed test cases
- Execute tests in parallel
- Integrate with GitHub Actions for Continuous Integration (CI)

---

## Author

**Tejaswini**

GitHub: https://github.com/TejaswiniSruthi

---
