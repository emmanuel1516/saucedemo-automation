package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.math.BigDecimal;
import java.util.List;

/**
 * Represents the SauceDemo checkout overview page.
 * Provides methods to retrieve product prices, subtotal,
 * tax and total, and complete the checkout process.
 */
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

    /**
     * Initializes the checkout overview page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Extracts the numeric value from a price string.
     * Uses BigDecimal to avoid floating-point precision issues.
     *
     * @param text the text containing the price
     * @return the extracted price as a BigDecimal
     * @throws NumberFormatException if the extracted value is not a valid number
     */
    private BigDecimal parsePrice(String text) {
        return new BigDecimal(
                text.substring(text.indexOf('$') + 1).trim()
        );
    }

    /**
     * Calculates the sum of all product prices displayed
     * on the checkout overview page.
     *
     * @return the sum of the product prices before tax
     * @throws org.openqa.selenium.TimeoutException if the product prices
     *         do not become visible within the configured timeout
     */
    public BigDecimal getProductsSum() {
        BigDecimal sum = BigDecimal.ZERO;

        for (WebElement productPrice :
                wait.until(ExpectedConditions.visibilityOfAllElements(productPrices))) {
            sum = sum.add(parsePrice(productPrice.getText()));
        }

        return sum;
    }

    /**
     * Retrieves the subtotal displayed on the checkout overview page.
     *
     * @return the displayed subtotal before tax
     */
    public BigDecimal getSubtotal() {
        return parsePrice(subtotalLabel.getText());
    }

    /**
     * Retrieves the tax amount displayed on the checkout overview page.
     *
     * @return the displayed tax amount
     */
    public BigDecimal getTax() {
        return parsePrice(taxLabel.getText());
    }

    /**
     * Retrieves the total price displayed on the checkout overview page.
     *
     * @return the displayed total price including tax
     */
    public BigDecimal getTotal() {
        return parsePrice(totalLabel.getText());
    }

    /**
     * Completes the checkout by clicking the finish button
     * once it becomes clickable.
     *
     * @throws org.openqa.selenium.TimeoutException if the finish button
     *         does not become clickable within the configured timeout
     */
    public void finishCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton))
                .click();
    }
}