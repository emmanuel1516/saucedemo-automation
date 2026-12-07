# SauceDemo Automation

This project is my final assignment for the EPAM Automated Testing course.

The goal is to automate the checkout process on [SauceDemo](https://www.saucedemo.com/) using Selenium WebDriver and run the tests on Chrome and Firefox in parallel.

## Assignment

### UC-1: Checkout with a single product

1. Open the SauceDemo website.
2. Log in as `standard_user`.
3. Add a product to the cart using its name as a parameter (for example, "Sauce Labs Backpack").
4. Open the cart and verify that the selected product is present.
5. Click on Checkout.
6. Enter the first name, last name and postal code.
7. Finish the checkout.
8. Verify the confirmation message "Thank you for your order!".

### UC-2: Checkout with multiple products

1. Open the SauceDemo website.
2. Log in as `standard_user`.
3. Add two different products to the cart using their names as parameters.
4. Open the cart and verify that both products are present.
5. Click on Checkout.
6. Enter the first name, last name and postal code.
7. Verify that the subtotal matches the sum of the individual product prices.
8. Verify that the final total matches the subtotal plus tax.
9. Finish the checkout.
10. Verify the confirmation message "Thank you for your order!".

### Technical requirements

- Use Selenium WebDriver.
- Support multiple browsers with parallel execution.
- Use CSS selectors and XPath locators.
- Follow the Page Object Model design pattern.
- Use a testing framework.
- Implement BDD scenarios using Given, When and Then.
- Use assertions to validate the expected results.
- Generate an HTML test execution report.
- Provide a clear project structure and documentation.

### Additional features

- Simple Factory design pattern.
- Logging with Log4j2.
- Thread-safe WebDriver management.
- JavaDoc documentation.
- Three additional smoke tests.

## Technologies

- Java 22
- Maven
- Selenium WebDriver
- TestNG
- Cucumber
- Allure
- Log4j2

## Project structure

- `pages`: Page Objects and web element interactions.
- `steps`: Cucumber step definitions and assertions.
- `hooks`: Browser setup and teardown.
- `runners`: Test execution.
- `utils`: WebDriver creation and management.
- `resources`: Feature files and configuration files.

I used Page Object Model with PageFactory to separate page interactions from test logic.

I also used the Simple Factory pattern to create the WebDriver and ThreadLocal to manage different browser instances during parallel execution.

In addition to the two required checkout scenarios, I added three smoke tests to verify the website title, login and adding a product to the cart.

## Requirements

- JDK 22
- Maven
- Google Chrome
- Mozilla Firefox

## How to run

Clone the repository:

```bash
git clone https://github.com/emmanuel1516/saucedemo-automation.git
cd saucedemo-automation
```

Run the tests:

```bash
mvn clean test
```

Both browsers run in parallel using the `testng.xml` configuration.

There are five scenarios executed on each browser, resulting in ten test executions.

You can also run `testng.xml` from IntelliJ IDEA.

## Allure report

After running the tests:

```bash
mvn allure:serve
```

The report will open in the browser.

The browser used for each scenario is included as an attachment in the report.

## Logs

Logs are displayed in the console and saved in:

`target/logs/automation.log`

## Documentation and References

The Java classes and methods are documented using JavaDoc.

- Selenium: https://www.selenium.dev/documentation/
- TestNG: https://testng.org/
- Cucumber: https://cucumber.io/docs/
- Maven: https://maven.apache.org/guides/
- Allure: https://allurereport.org/docs/
- Log4j2: https://logging.apache.org/log4j/2.x/

## Author

Emmanuel Martínez