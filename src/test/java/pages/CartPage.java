package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = "[data-test='inventory-item-name']")
    private List<WebElement> productNames;

    @FindBy(css = "[data-test='checkout']")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean containsProduct(String productName) {
        return productNames.stream()
                .anyMatch(product -> product.getText().equals(productName));
    }

    public void checkout() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-test='checkout']")
        )).click();
    }
}