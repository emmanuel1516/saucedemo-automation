package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Represents the SauceDemo inventory page.
 * Provides methods to select products, check the cart
 * product count and navigate to the shopping cart.
 */
public class InventoryPage extends BasePage {

    @FindBy(css = ".inventory_list")
    private WebElement inventoryList;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(css = "[data-test='shopping-cart-link']")
    private WebElement cartLink;

    /**
     * Initializes the inventory page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Waits for the inventory list to become visible.
     *
     * @return true if the inventory list is displayed
     * @throws org.openqa.selenium.TimeoutException if the inventory list
     *         does not become visible within the configured timeout
     */
    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(inventoryList))
                .isDisplayed();
    }

    /**
     * Adds the specified product to the shopping cart.
     * Uses a dynamic XPath to locate the button based on the product name.
     *
     * @param productName the name of the product to add
     */
    public void addProductToCart(String productName) {
        By addToCartButton = By.xpath(
                "//div[@data-test='inventory-item']" +
                        "[.//div[@data-test='inventory-item-name' and text()='"
                        + productName + "']]//button"
        );

        wait.until(ExpectedConditions.elementToBeClickable(
                addToCartButton
        )).click();
    }

    /**
     * Retrieves the number of products displayed in the shopping cart badge.
     *
     * @return the number of products in the cart
     * @throws org.openqa.selenium.TimeoutException if the cart badge
     *         does not become visible within the configured timeout
     */
    public int getCartProductCount() {
        return Integer.parseInt(
                wait.until(ExpectedConditions.visibilityOf(cartBadge))
                        .getText()
        );
    }

    /**
     * Navigates to the shopping cart page.
     */
    public void openCart() {
        cartLink.click();
    }
}