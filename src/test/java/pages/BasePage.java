package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all Page Objects in the framework.
 * Provides shared WebDriver access, explicit waits and
 * PageFactory initialization to avoid code duplication.
 */
public abstract class BasePage {

    /**
     * WebDriver instance used to interact with the browser.
     */
    protected final WebDriver driver;

    /**
     * Explicit wait used to synchronize interactions with web elements.
     */
    protected final WebDriverWait wait;

    /**
     * Initializes the Page Object with the provided WebDriver,
     * configures an explicit wait of 10 seconds and initializes
     * elements declared with the FindBy annotation.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }
}