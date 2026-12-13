# SauceDemo Automation

End-to-end UI test automation for the demo e-commerce site [saucedemo.com](https://www.saucedemo.com/), built with **Selenium WebDriver**, **TestNG** and **Maven** in Java, using the **Page Object Model (POM)** design pattern.

## Tech Stack

| Tool | Version |
| --- | --- |
| Java | 21 |
| Selenium WebDriver (`selenium-java`) | 4.27.0 |
| TestNG | 7.10.2 |
| Maven (compiler plugin) | 3.13.0 |
| Browser | Google Chrome (ChromeDriver) |

## Project Structure

```
SauceDemoAuomation/
├── pom.xml                 
├── testng.xml              
├── src/
│   ├── page/               
│   │   ├── LoginPage.java
│   │   ├── ProductPage.java
│   │   ├── CartPage.java
│   │   └── CheckoutPage.java
│   └── test/               
│       ├── BaseTest.java       
│       ├── LoginTest.java
│       ├── ProductTest.java
│       ├── CartTest.java
│       └── CheckoutTest.java
└── test-output/            
```

## Test Coverage

| Class | Test | What it verifies |
| --- | --- | --- |
| `LoginTest` | `validLogin` | Login with `standard_user` lands on the inventory page |
| | `invalidLogin` | Wrong username shows the "do not match" error |
| | `emptyUsername` | Empty username shows "Username is required" |
| `ProductTest` | `openProductDetails` | Opening a product shows the correct details page |
| | `sortByPriceHighToLow` | Sorting by *Price (high to low)* puts Sauce Labs Fleece Jacket first |
| | `scrollDownAndUp` | Page scrolls down and up and the "Products" title is still shown |
| `CartTest` | `addTwoProductsToCart` | Backpack and Bike Light are added, and the cart has exactly those 2 items |
| `CheckoutTest` | `completeOrder` | Full flow (add to cart → checkout → finish) shows "Thank you for your order!" |

**Total: 8 test methods across 4 test classes.**

## Prerequisites

- JDK 21 or higher
- Apache Maven 3.6+
- Google Chrome (latest). Selenium 4.6+ downloads the matching ChromeDriver automatically via Selenium Manager.
- Internet access (tests run against the live saucedemo.com site)

## Getting Started

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd SauceDemoAutomation-master/SauceDemoAuomation
   ```

2. **Install dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

## Running the Tests

**Using TestNG in an IDE (Eclipse / IntelliJ):**
Right-click `testng.xml` → *Run As* → *TestNG Suite*.

**Using Maven:**
```bash
mvn test
```


## Test Data

| Field | Value |
| --- | --- |
| URL | https://www.saucedemo.com/ |
| Username | `standard_user` |
| Password | `secret_sauce` |

These are the public demo credentials provided by Sauce Labs on the login page.

## Reports

After each run, TestNG generates reports in the `test-output/` folder:

- `index.html` : main TestNG report
- `emailable-report.html` : compact report that can be shared by email
- `testng-results.xml` : raw results
- `junitreports/` : JUnit-style XML reports

Latest recorded run: **8 passed, 0 failed, 0 skipped**.

## Key Design Points

- **Page Object Model**: locators and page actions are kept in `src/page`, test logic stays in `src/test`.
- **BaseTest**: opens Chrome before each test, maximizes the window, sets a 10 second implicit wait, disables the Chrome password manager popups, and quits the browser after each test.
- **Explicit waits**: `CartPage` uses `WebDriverWait` to wait for cart items to be visible.
- **Reusable login**: `loginAsStandardUser()` in `BaseTest` is shared by all tests that need a logged-in session.

## Possible Improvements

- Replace `Thread.sleep` based `waitSeconds()` calls with explicit waits
- Add the Maven Surefire plugin for `mvn test` and CI support
- Add screenshots on test failure
- Move test data (credentials, URLs) to a properties file
- Add data-driven tests (`@DataProvider`) for more login scenarios
- Add cross-browser support (Firefox, Edge)

## Author

RoshiniGopi / https://github.com/RoshiniGopi
