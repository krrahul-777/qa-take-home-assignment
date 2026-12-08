# QA Assignment - OrangeHRM & ReqRes

This project contains manual test cases for the OrangeHRM login scenarios along with two separate test automation suites using Java, Maven and TestNG.

## Applications Under Test
- **UI App:** OrangeHRM Demo (`https://opensource-demo.orangehrmlive.com/`) — Login module test cases (`TC-01`, `TC-03`, `TC-05`).
- **API App:** ReqRes (`https://reqres.in`) — REST API tests for user retrieval, user creation and login validation with missing password.

## Folder Structure
- `test-cases/` — Manual test cases for the Login module (`manual-test-cases.md` and `OrangeHRM_LoginPage_Manual_Test_Cases.xlsx`).
- `ui-tests/` — Selenium WebDriver, TestNG and Page Object Model (POM) suite for UI tests.
- `api-tests/` — Rest Assured and TestNG suite for API tests.
- `README.md` — Project overview and instructions for running the test suites.

## Tools & Frameworks
- **Language:** Java
- **Build Tool:** Maven
- **Test Framework:** TestNG
- **UI Testing:** Selenium WebDriver (Page Object Model)
- **API Testing:** Rest Assured

## How to Run the Tests

### Option 1: Using Eclipse IDE
1. Open Eclipse and import both `ui-tests` and `api-tests` as **Existing Maven Projects**.
2. Right-click `ui-tests/testng.xml` -> **Run As -> TestNG Suite** to execute the UI tests.
   - Check the generated `.html` report after execution.
3. Right-click `api-tests/testng.xml` -> **Run As -> TestNG Suite** to execute the API tests.

### Option 2: Using Command Line / Terminal (Maven)
- **Run UI tests:** `cd ui-tests` then `mvn test`
- **Run API tests:** `cd api-tests` then `mvn test`

## Notes & Limitations
- OrangeHRM uses public demo credentials (`Admin` / `admin123`).
- API tests in `ReqResApiTest` target `https://reqres.in`.