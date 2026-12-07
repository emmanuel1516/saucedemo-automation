# SauceDemo Automation

This project is my final assignment for the EPAM Automated Testing course.

The goal is to automate the checkout process on https://www.saucedemo.com/ using Selenium WebDriver and run the tests on Chrome and Firefox in parallel.

## Assignment

### UC-1: Checkout with a single product

1. Open the SauceDemo website.
2. Log in as standard_user.
3. Add a product to the cart using its name as a parameter.
4. Open the cart and verify that the product is present.
5. Click on Checkout.
6. Enter the first name, last name and postal code.
7. Finish the checkout.
8. Verify the message "Thank you for your order!".

### UC-2: Checkout with multiple products

1. Open the SauceDemo website.
2. Log in as standard_user.
3. Add two different products to the cart.
4. Open the cart and verify that both products are present.
5. Click on Checkout.
6. Enter the first name, last name and postal code.
7. Verify the subtotal and total price.
8. Finish the checkout.
9. Verify the message "Thank you for your order!".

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

Both browsers run in parallel using the testng.xml configuration.

You can also run testng.xml from IntelliJ IDEA.

## Allure report

After running the tests:

```bash
mvn allure:serve
```

The report will open in the browser.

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