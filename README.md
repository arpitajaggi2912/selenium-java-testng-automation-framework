![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green)
![TestNG](https://img.shields.io/badge/TestNG-7.x-blue)
![Maven](https://img.shields.io/badge/Maven-Build-yellow)
![Automation](https://img.shields.io/badge/Test%20Type-Automation-brightgreen)
![Platform](https://img.shields.io/badge/Platform-Web-lightgrey)
![CI](https://github.com/<your-username>/<repo-name>/actions/workflows/selenium-ci.yml/badge.svg)


## Selenium Java TestNG Automation Framework

A robust end-to-end test automation framework built using Selenium WebDriver, Java, TestNG, Maven, and GitHub Actions CI, featuring data-driven testing, Extent HTML reports, and failure screenshots.
---

## Tech Stack
- Java (JDK 21)
- Selenium WebDriver
- TestNG
- Maven
- Extent Reports
- Apache POI (Excel)
- Git & GitHub

## Key Highlights

- Page Object Model (POM) design
- TestNG-based execution
- Data-driven testing using Excel
- Extent HTML reporting
- Screenshot capture on test failure
- CI/CD integration using GitHub Actions
- Maven build & dependency management
---

## Framework Structure
selenium-framework
 ├── src
 │   ├── main
 │   │   └── java
 │   └── test
 │       ├── java
 │       │   ├── base        # BaseTest (driver, setup, teardown)
 │       │   ├── pages      # Page Object classes
 │       │   ├── tests      # TestNG test classes
 │       │   └── utils      # Utilities (Extent, Excel, Screenshot)
 │       └── resources
 │           └── testdata   # Excel test data
 ├── test-output             # Extent reports & screenshots
 ├── .github/workflows       # CI configuration
 ├── pom.xml
 └── README.md


---

##  Features Implemented
- Selenium automation using Java
- TestNG test execution
- Page Object Model design pattern
- Explicit waits for stable execution
- WebDriverManager for browser driver management
- Modular and reusable test structure

---

##  Application Under Test
- **OrangeHRM Demo Website**  
  https://opensource-demo.orangehrmlive.com/

---
## Test Scenarios Automated
- Valid login with correct credentials
- Login with invalid password
- Login with empty credentials
- Excel-driven test execution using TestNG DataProvider

##  How to Run the Tests

### Option 1: Using TestNG
1. Clone the repository
2. Import project as **Maven Project** in Eclipse
3. Right-click on `LoginTest.java`
4. Select **Run As → TestNG Test**

### Option 2: Using Maven
Run the following command:
```bash
mvn test


## Reporting & Screenshots
- Extent HTML Report generated after every run
- Automatic screenshots captured on failure
- Screenshots embedded directly inside Extent Report
- Reports uploaded as GitHub Actions artifacts

---

## Future Enhancements
- Cross-browser execution (Chrome, Firefox)
- API automation using Rest Assured
- Parallel execution
- Retry logic for flaky tests
- Cloud execution (BrowserStack / Selenium Grid)


🔄 CI/CD – GitHub Actions
-Tests automatically run on every push to master
-Maven build + TestNG execution
-Extent report uploaded as downloadable artifact
📍 Location:
-GitHub → Actions → Selenium CI → Artifacts

👩‍💻 Author

Arpita Jaggi
QA Analyst | Manual & Automation Testing
Selenium | TestNG | API | CI/CD

📌 Passionate about building scalable, reliable test automation frameworks.
