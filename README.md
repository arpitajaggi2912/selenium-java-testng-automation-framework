![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green)
![TestNG](https://img.shields.io/badge/TestNG-7.x-blue)
![Maven](https://img.shields.io/badge/Maven-Build-yellow)
![Automation](https://img.shields.io/badge/Test%20Type-Automation-brightgreen)
![Platform](https://img.shields.io/badge/Platform-Web-lightgrey)
![CI](https://github.com/<your-username>/<repo-name>/actions/workflows/selenium-ci.yml/badge.svg)


## Selenium Java TestNG Automation Framework

This project is a Selenium-based automation framework built using Java, TestNG, Maven, and Page Object Model (POM).
It is designed for UI automation with reporting, data-driven testing, and reusable components.

---

## Tech Stack
- Java (JDK 21)
- Selenium WebDriver
- TestNG
- Maven
- Extent Reports
- Apache POI (Excel)
- Git & GitHub


---

## Framework Structure
src/test/java
 ├── base        → BaseTest (WebDriver setup & teardown)
 ├── pages       → Page Object classes
 ├── tests       → TestNG test classes
 ├── utils       → Utilities (Extent, Excel, Screenshot)
src/test/resources
 └── testdata    → Excel test data
├── pom.xml
└── README.md


---

## ✅ Features Implemented
- Selenium automation using Java
- TestNG test execution
- Page Object Model design pattern
- Explicit waits for stable execution
- WebDriverManager for browser driver management
- Modular and reusable test structure

---

## 🌐 Application Under Test
- **OrangeHRM Demo Website**  
  https://opensource-demo.orangehrmlive.com/

---
## Test Scenarios Automated
- Valid login with correct credentials
- Invalid login with incorrect credentials
- Dashboard verification after successful login


## ▶️ How to Run the Tests

### Option 1: Using TestNG
1. Clone the repository
2. Import project as **Maven Project** in Eclipse
3. Right-click on `LoginTest.java`
4. Select **Run As → TestNG Test**

### Option 2: Using Maven
Run the following command:
```bash
mvn test


## Reports
- Extent HTML report is generated after execution
- Failure screenshots are captured automatically
Location: test-output/ExtentReport.html


---

## Future Enhancements
- Cross-browser execution
- CI/CD integration with Jenkins
- API automation using Rest Assured

## CI/CD Integration
This framework is integrated with GitHub Actions.
On every push to the master branch:
- Maven tests are executed
- Headless Chrome is used
- Test results are available in Actions logs



👩‍💻 Author

Arpita Jaggi
QA Analyst | Selenium Automation | Manual & Automation Testing
