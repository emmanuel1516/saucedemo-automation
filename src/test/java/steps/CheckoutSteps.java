package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;
import utils.DriverFactory;
import io.qameta.allure.Allure;
import org.testng.Reporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.math.BigDecimal;

/**
 * Contains the Cucumber step definitions for the SauceDemo
 * smoke tests and checkout scenarios.
 *
 * Connects Gherkin scenarios with Page Objects and uses
 * TestNG assertions to validate the expected results.
 */
public class CheckoutSteps {

    private static final Logger logger =
            LogManager.getLogger(CheckoutSteps.class);

    /**
     * Opens the SauceDemo website using the current WebDriver instance.
     * Updates the Allure test name and history ID with the browser name
     * when the current test context is available.
     */
    @Given("the user opens the SauceDemo website")
    public void openWebsite() {
        String browserParameter = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        final String browser = browserParameter == null
                ? "chrome"
                : browserParameter;

        // Distinguish browser executions in the Allure report
        // when the current test context is available.
        Allure.getLifecycle().getCurrentTestCase().ifPresent(uuid -> {
            Allure.getLifecycle().updateTestCase(uuid, result -> {
                result.setHistoryId(result.getHistoryId() + "-" + browser);
                result.setName(result.getName() + " [" + browser + "]");
            });
        });

        logger.info("Opening SauceDemo website");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.openPage();
    }

    /**
     * Verifies that the current page title matches the expected title.
     *
     * @param expectedTitle the expected page title
     * @throws AssertionError if the titles do not match
     */
    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = DriverFactory.getDriver().getTitle();

        logger.info("Expected title: {}, Actual title: {}",
                expectedTitle, actualTitle);

        Assert.assertEquals(actualTitle, expectedTitle);
    }

    /**
     * Submits the login credentials provided by the Gherkin scenario.
     *
     * @param username the username used to log in
     * @param password the password used to log in
     */
    @When("the user logs in with {string} and {string}")
    public void login(String username, String password) {
        logger.info("Logging in as: {}", username);

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(username, password);
    }

    /**
     * Verifies that the inventory page is displayed after login.
     *
     * @throws AssertionError if the inventory visibility assertion fails
     * @throws org.openqa.selenium.TimeoutException if the inventory list
     *         does not become visible within the configured timeout
     */
    @Then("the inventory page should be displayed")
    public void verifyInventoryPage() {
        logger.info("Verifying inventory page");

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        Assert.assertTrue(inventoryPage.isDisplayed(),
                "Inventory page is not displayed");
    }

    /**
     * Adds a product to the shopping cart using its name.
     *
     * @param productName the name of the product to add
     */
    @When("the user adds {string} to the cart")
    public void addProductToCart(String productName) {
        logger.info("Adding product to cart: {}", productName);

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.addProductToCart(productName);
    }

    /**
     * Verifies that the shopping cart badge displays
     * the expected number of products.
     *
     * @param expectedCount the expected number of products in the cart
     * @throws AssertionError if the product count does not match
     */
    @Then("the cart should contain {int} product")
    public void verifyCartProductCount(int expectedCount) {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        int actualCount = inventoryPage.getCartProductCount();

        logger.info("Expected cart count: {}, Actual cart count: {}",
                expectedCount, actualCount);

        Assert.assertEquals(actualCount, expectedCount);
    }

    /**
     * Opens the shopping cart from the inventory page.
     */
    @When("the user opens the cart")
    public void openCart() {
        logger.info("Opening shopping cart");

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.openCart();
    }

    /**
     * Verifies that the specified product is present in the shopping cart.
     *
     * @param productName the name of the expected product
     * @throws AssertionError if the product presence assertion fails
     * @throws org.openqa.selenium.TimeoutException if the cart page
     *         does not load or the product is not found within the timeout
     */
    @Then("the cart should contain {string}")
    public void verifyProductInCart(String productName) {
        logger.info("Verifying product in cart: {}", productName);

        CartPage cartPage =
                new CartPage(DriverFactory.getDriver());

        Assert.assertTrue(
                cartPage.containsProduct(productName),
                "Product not found: " + productName
        );
    }

    /**
     * Starts the checkout process from the shopping cart.
     */
    @When("the user proceeds to checkout")
    public void proceedToCheckout() {
        logger.info("Proceeding to checkout");

        CartPage cartPage =
                new CartPage(DriverFactory.getDriver());

        cartPage.checkout();
    }

    /**
     * Enters the customer information and submits the checkout form.
     *
     * @param firstName the customer's first name
     * @param lastName the customer's last name
     * @param postalCode the customer's postal code
     */
    @When("the user enters {string}, {string} and {string}")
    public void enterInformation(String firstName,
                                 String lastName,
                                 String postalCode) {
        logger.info("Entering checkout information");

        CheckoutInformationPage informationPage =
                new CheckoutInformationPage(DriverFactory.getDriver());

        informationPage.fillInformation(firstName, lastName, postalCode);
        informationPage.continueCheckout();
    }

    /**
     * Validates the subtotal and total displayed on the checkout overview page.
     *
     * The expected subtotal is calculated from the individual product prices.
     * The expected total is calculated by adding the displayed tax
     * to the expected subtotal.
     *
     * @throws AssertionError if the subtotal or total does not match
     *         the calculated value
     */
    @Then("the checkout prices should be correct")
    public void verifyCheckoutPrices() {
        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(DriverFactory.getDriver());

        BigDecimal expectedSubtotal = overviewPage.getProductsSum();
        BigDecimal actualSubtotal = overviewPage.getSubtotal();

        logger.info("Expected subtotal: {}, Actual subtotal: {}",
                expectedSubtotal, actualSubtotal);

        // Compare numeric values regardless of their decimal scale.
        Assert.assertEquals(
                actualSubtotal.compareTo(expectedSubtotal),
                0,
                "Incorrect subtotal"
        );

        BigDecimal expectedTotal =
                expectedSubtotal.add(overviewPage.getTax());

        BigDecimal actualTotal = overviewPage.getTotal();

        logger.info("Expected total: {}, Actual total: {}",
                expectedTotal, actualTotal);

        Assert.assertEquals(
                actualTotal.compareTo(expectedTotal),
                0,
                "Incorrect total"
        );
    }

    /**
     * Finishes the checkout process by submitting the order.
     */
    @When("the user finishes the checkout")
    public void finishCheckout() {
        logger.info("Finishing checkout");

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(DriverFactory.getDriver());

        overviewPage.finishCheckout();
    }

    /**
     * Verifies that the order confirmation message
     * matches the expected message.
     *
     * @param expectedMessage the expected order confirmation message
     * @throws AssertionError if the confirmation messages do not match
     */
    @Then("the confirmation message should be {string}")
    public void verifyConfirmation(String expectedMessage) {
        CheckoutCompletePage completePage =
                new CheckoutCompletePage(DriverFactory.getDriver());

        String actualMessage = completePage.getConfirmationMessage();

        logger.info("Expected confirmation: {}, Actual confirmation: {}",
                expectedMessage, actualMessage);

        Assert.assertEquals(actualMessage, expectedMessage);
    }
}