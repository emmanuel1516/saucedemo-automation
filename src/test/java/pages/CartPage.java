package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Represents the SauceDemo shopping cart page.
 * Provides methods to verify the selected products
 * and proceed to checkout.
 */
public class CartPage extends BasePage {

    private final By productNames = By.cssSelector(
            "[data-test='cart-list'] [data-test='inventory-item-name']"
    );

    private final By checkoutButton = By.cssSelector(
            "[data-test='checkout']"
    );

    /**
     * Initializes the cart page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public CartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Verifies that the specified product is present in the shopping cart.
     * Waits for the cart page to load and retrieves the product elements
     * again if the DOM changes during validation.
     *
     * @param productName the name of the product to find
     * @return true if the specified product is found
     * @throws org.openqa.selenium.TimeoutException if the cart page
     *         does not load or the product is not found within the configured timeout
     */
    public boolean containsProduct(String productName) {
        wait.until(ExpectedConditions.urlContains("cart.html"));

        return wait.until(ExpectedConditions.refreshed(
                currentDriver -> currentDriver.findElements(productNames)
                        .stream()
                        .anyMatch(product -> product.getText().equals(productName))
        ));
    }

    /**
     * Proceeds to checkout once the checkout button is clickable.
     *
     * @throws org.openqa.selenium.TimeoutException if the checkout button
     *         does not become clickable within the configured timeout
     */
    public void checkout() {
        wait.until(ExpectedConditions.elementToBeClickable(
                checkoutButton
        )).click();
    }
}