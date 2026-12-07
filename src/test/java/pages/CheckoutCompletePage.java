package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Represents the SauceDemo checkout completion page.
 * Provides access to the order confirmation message.
 */
public class CheckoutCompletePage extends BasePage {

    @FindBy(css = "[data-test='complete-header']")
    private WebElement confirmationMessage;

    /**
     * Initializes the checkout completion page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Retrieves the order confirmation message once it becomes visible.
     *
     * @return the confirmation message displayed on the page
     * @throws org.openqa.selenium.TimeoutException if the confirmation message
     *         does not become visible within the configured timeout
     */
    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOf(confirmationMessage))
                .getText();
    }
}