package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DriverFactory;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.CheckoutCompletePage;

import java.math.BigDecimal;

public class CheckoutSteps {

    @Given("the user opens the SauceDemo website")
    public void openWebsite() {
        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.openPage();
    }

    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = DriverFactory.getDriver().getTitle();

        Assert.assertEquals(actualTitle, expectedTitle);
    }

    @When("the user logs in with {string} and {string}")
    public void login(String username, String password) {
        LoginPage loginPage =
                new LoginPage(DriverFactory.getDriver());

        loginPage.login(username, password);
    }

    @Then("the inventory page should be displayed")
    public void verifyInventoryPage() {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        Assert.assertTrue(inventoryPage.isDisplayed(),
                "Inventory page is not displayed");
    }

    @When("the user adds {string} to the cart")
    public void addProductToCart(String productName) {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.addProductToCart(productName);
    }

    @Then("the cart should contain {int} product")
    public void verifyCartProductCount(int expectedCount) {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        Assert.assertEquals(
                inventoryPage.getCartProductCount(),
                expectedCount
        );
    }

    @When("the user opens the cart")
    public void openCart() {
        InventoryPage inventoryPage =
                new InventoryPage(DriverFactory.getDriver());

        inventoryPage.openCart();
    }

    @Then("the cart should contain {string}")
    public void verifyProductInCart(String productName) {
        CartPage cartPage =
                new CartPage(DriverFactory.getDriver());

        Assert.assertTrue(
                cartPage.containsProduct(productName),
                "Product not found: " + productName
        );
    }

    @When("the user proceeds to checkout")
    public void proceedToCheckout() {
        CartPage cartPage =
                new CartPage(DriverFactory.getDriver());

        cartPage.checkout();
    }

    @When("the user enters {string}, {string} and {string}")
    public void enterInformation(String firstName,
                                 String lastName,
                                 String postalCode) {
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

        Assert.assertEquals(
                actualSubtotal.compareTo(expectedSubtotal),
                0,
                "Incorrect subtotal"
        );

        BigDecimal expectedTotal =
                expectedSubtotal.add(overviewPage.getTax());

        Assert.assertEquals(
                overviewPage.getTotal().compareTo(expectedTotal),
                0,
                "Incorrect total"
        );
    }

    @When("the user finishes the checkout")
    public void finishCheckout() {
        CheckoutOverviewPage overviewPage =
                new CheckoutOverviewPage(DriverFactory.getDriver());

        overviewPage.finishCheckout();
    }

    @Then("the confirmation message should be {string}")
    public void verifyConfirmation(String expectedMessage) {
        CheckoutCompletePage completePage =
                new CheckoutCompletePage(DriverFactory.getDriver());

        Assert.assertEquals(
                completePage.getConfirmationMessage(),
                expectedMessage
        );
    }
}