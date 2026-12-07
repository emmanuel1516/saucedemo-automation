package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.List;

public class CheckoutOverviewPage extends BasePage {

    @FindBy(css = "[data-test='inventory-item-price']")
    private List<WebElement> productPrices;

    @FindBy(css = "[data-test='subtotal-label']")
    private WebElement subtotalLabel;

    @FindBy(css = "[data-test='tax-label']")
    private WebElement taxLabel;

    @FindBy(css = "[data-test='total-label']")
    private WebElement totalLabel;

    @FindBy(css = "[data-test='finish']")
    private WebElement finishButton;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    private BigDecimal parsePrice(String text) {
        return new BigDecimal(
                text.substring(text.indexOf('$') + 1).trim()
        );
    }

    public BigDecimal getProductsSum() {
        BigDecimal sum = BigDecimal.ZERO;

        for (WebElement productPrice :
                wait.until(ExpectedConditions.visibilityOfAllElements(productPrices))) {
            sum = sum.add(parsePrice(productPrice.getText()));
        }

        return sum;
    }

    public BigDecimal getSubtotal() {
        return parsePrice(subtotalLabel.getText());
    }

    public BigDecimal getTax() {
        return parsePrice(taxLabel.getText());
    }

    public BigDecimal getTotal() {
        return parsePrice(totalLabel.getText());
    }

    public void finishCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton))
                .click();
    }
}