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

public class CheckoutSteps {

    private static final Logger logger =
            LogManager.getLogger(CheckoutSteps.class);

    @Given("the user opens the SauceDemo website")
    public void openWebsite() {
        String browserParameter = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        final String browser = browserParameter == null
                ? "chrome"
                : browserParameter;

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

    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = DriverFactory.getDriver().getTitle();

        logger.info("Expected title: {}, Actual title: {}",
                expectedTitle, actualTitle);

        Assert.assertEquals(actualTitle, expectedTitle);
    }

    @When("the user logs in with {string} and {string}")
    public void login(String username, String password) {
        logger.info("Logging in as: {}", username);

        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(username, password);
    }

    @Then("the inventory page should be displayed")
    public void verifyInventoryPage() {
        logger.info("Verifying inventory page");

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        Assert.assertTrue(inventoryPage.isDisplayed(),
                "Inventory page is not displayed");
    }

    @When("the user adds {string} to the cart")
    public void addProductToCart(String productName) {
        logger.info("Adding product to cart: {}", productName);

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.addProductToCart(productName);
    }

    @Then("the cart should contain {int} product")
    public void verifyCartProductCount(int expectedCount) {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        int actualCount = inventoryPage.getCartProductCount();

        logger.info("Expected cart count: {}, Actual cart count: {}",
                expectedCount, actualCount);

        Assert.assertEquals(actualCount, expectedCount);
    }

    @When("the user opens the cart")
    public void openCart() {
        logger.info("Opening shopping cart");

        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.openCart();
    }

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

    @When("the user proceeds to checkout")
    public void proceedToCheckout() {
        logger.info("Proceeding to checkout");

        CartPage cartPage =
                new CartPage(DriverFactory.getDriver());

        cartPage.checkout();
    }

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

    @Then("the checkout prices should be correct")
    public void verifyCheckoutPrices() {
        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(DriverFactory.getDriver());

        BigDecimal expectedSubtotal = overviewPage.getProductsSum();
        BigDecimal actualSubtotal = overviewPage.getSubtotal();

        logger.info("Expected subtotal: {}, Actual subtotal: {}",
                expectedSubtotal, actualSubtotal);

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

    @When("the user finishes the checkout")
    public void finishCheckout() {
        logger.info("Finishing checkout");

        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(DriverFactory.getDriver());

        overviewPage.finishCheckout();
    }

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