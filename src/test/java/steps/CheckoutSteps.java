package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import utils.DriverFactory;

public class CheckoutSteps {

    @Given("the user opens the SauceDemo website")
    public void openWebsite() {
        DriverFactory.getDriver().get("https://www.saucedemo.com/");
    }

    @Then("the page title should be {string}")
    public void verifyPageTitle(String expectedTitle) {
        String actualTitle = DriverFactory.getDriver().getTitle();

        Assert.assertEquals(actualTitle, expectedTitle);
    }

}
