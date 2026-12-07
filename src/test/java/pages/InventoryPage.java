package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class InventoryPage extends BasePage {

    @FindBy(css = ".inventory_list")
    private WebElement inventoryList;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(css = "[data-test='shopping-cart-link']")
    private WebElement cartLink;

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(inventoryList))
                .isDisplayed();
    }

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

    public int getCartProductCount() {
        return Integer.parseInt(
                wait.until(ExpectedConditions.visibilityOf(cartBadge))
                        .getText()
        );
    }

    public void openCart() {
        cartLink.click();
    }
}