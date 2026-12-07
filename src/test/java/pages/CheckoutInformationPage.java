package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Represents the SauceDemo checkout information page.
 * Provides methods to enter customer information
 * and continue to the checkout overview.
 */
public class CheckoutInformationPage extends BasePage {

    @FindBy(css = "[data-test='firstName']")
    private WebElement firstNameInput;

    @FindBy(css = "[data-test='lastName']")
    private WebElement lastNameInput;

    @FindBy(css = "[data-test='postalCode']")
    private WebElement postalCodeInput;

    @FindBy(css = "[data-test='continue']")
    private WebElement continueButton;

    /**
     * Initializes the checkout information page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Fills in the customer information required for checkout.
     * Waits for the first name field to become visible before entering the data.
     *
     * @param firstName the customer's first name
     * @param lastName the customer's last name
     * @param postalCode the customer's postal code
     * @throws org.openqa.selenium.TimeoutException if the first name field
     *         does not become visible within the configured timeout
     */
    public void fillInformation(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput))
                .sendKeys(firstName);

        lastNameInput.sendKeys(lastName);
        postalCodeInput.sendKeys(postalCode);
    }

    /**
     * Submits the customer information by clicking the continue button.
     */
    public void continueCheckout() {
        continueButton.click();
    }
}