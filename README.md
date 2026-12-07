# SauceDemo Automation

This project is my final assignment for the EPAM Automated Testing course.

## Task description

### End-to-end flow

Focus: User completes full flow from login to checkout

Launch URL: https://www.saucedemo.com/

### UC-1 Checkout Flow (one item)

1. Login with standard_user.
2. Add a specific product to the cart (parametrize product name, e.g., "Sauce Labs Backpack").
3. Go to Cart and validate the item is present.
4. Proceed to Checkout.
5. Fill in Information form (First Name, Last Name, Zip).
6. Complete checkout and validate success message: "Thank you for your order!”

### UC-2 Checkout Flow (several items)

1. Login with standard_user.
2. Add a specific product to the cart (parametrize product name, e.g., "Sauce Labs Backpack").
3. Add another product to the cart.
4. Go to Cart and validate both items are present.
5. Proceed to Checkout.
6. Fill in Information form (First Name, Last Name, Zip).
7. Validate final price equals the sum of both product prices.
8. Complete checkout and validate success message: "Thank you for your order!”

### Technical Requirements

- Tool: Selenium WebDriver
- Browsers: Chrome, Firefox (Run in Parallel)
- Pattern: Page Object Model (POM)
- Locators: CSS Selectors, Xpath
- Reporting: Allure (or similar HTML report)
- Documentation: README.md with execution and report instructions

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

The checkout price validation checks that the subtotal matches the sum of the individual product prices and that the final total matches the subtotal plus tax.

In addition to the two required checkout scenarios, I added three smoke tests to verify the website title, login and adding a product to the cart.

The Java classes and methods are documented using JavaDoc.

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

Five scenarios are executed on each browser, resulting in ten test executions.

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

- Selenium: https://www.selenium.dev/documentation/
- TestNG: https://testng.org/
- Cucumber: https://cucumber.io/docs/
- Maven: https://maven.apache.org/guides/
- Allure: https://allurereport.org/docs/
- Log4j2: https://logging.apache.org/log4j/2.x/

## Author

Emmanuel Martínez