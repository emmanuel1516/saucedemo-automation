package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By productNames = By.cssSelector(
            "[data-test='cart-list'] [data-test='inventory-item-name']"
    );

    private final By checkoutButton = By.cssSelector(
            "[data-test='checkout']"
    );

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean containsProduct(String productName) {
        wait.until(ExpectedConditions.urlContains("cart.html"));

        return wait.until(ExpectedConditions.refreshed(
                currentDriver -> currentDriver.findElements(productNames)
                        .stream()
                        .anyMatch(product -> product.getText().equals(productName))
        ));
    }

    public void checkout() {
        wait.until(ExpectedConditions.elementToBeClickable(
                checkoutButton
        )).click();
    }
}