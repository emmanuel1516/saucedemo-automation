package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DriverFactory;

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
}