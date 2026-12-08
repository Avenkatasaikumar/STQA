# STQA - Selenium Defect Analysis Project

## Overview
A software testing project that validates a registration form using Selenium WebDriver, Java, TestNG, and Maven.

## Technologies
- Java 17
- Selenium WebDriver 4.31.0
- TestNG 7.11.0
- Maven
- HTML, CSS, JavaScript
- Chrome

## Features
- Registration form validation
- Required-field validation
- Password matching
- Email validation
- Country selection
- CAPTCHA verification and refresh
- Reset functionality
- Mobile responsiveness

## Test Cases
1. Registration page verification
2. Successful registration
3. Password mismatch
4. Empty form submission
5. Invalid email
6. Incorrect CAPTCHA
7. Reset button
8. Default country
9. Minimum password length
10. CAPTCHA refresh
11. Reset after validation error
12. Mobile responsiveness

## Execution

Start the application in the first terminal:

    python3 -m http.server 8000 --directory src/main/resources

Run tests in a second terminal:

    mvn test

Generate the HTML report:

    mvn surefire-report:report

## Latest Test Results

| Metric | Result |
|---|---:|
| Total tests | 12 |
| Passed | 12 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |

## Reports and Evidence
- evidence/baseline/ - Baseline screenshots
- evidence/final/ - Final screenshots
- reports/test-execution-report.html - HTML execution report
- reports/defect-report.md - Defect analysis

## Defect Analysis
No confirmed defects were observed in the 12 executed test cases. This conclusion is limited to the tested scenarios.

## Limitations
- No backend or database persistence.
- CAPTCHA is client-side and not production-grade security.
- Tests executed using headless Chrome in GitHub Codespaces.

## Author
STQA - Software Testing and Quality Assurance Project
