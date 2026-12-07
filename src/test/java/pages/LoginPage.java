package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Represents the SauceDemo login page.
 * Provides methods to open the website and perform user authentication.
 */
public class LoginPage extends BasePage {

    @FindBy(css = "#user-name")
    private WebElement usernameInput;

    @FindBy(css = "#password")
    private WebElement passwordInput;

    @FindBy(css = "#login-button")
    private WebElement loginButton;

    /**
     * Initializes the login page with the provided WebDriver.
     *
     * @param driver the WebDriver instance associated with the current browser session
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigates to the SauceDemo website.
     */
    public void openPage() {
        driver.get("https://www.saucedemo.com/");
    }

    /**
     * Submits the provided login credentials.
     * Waits for the username field to be visible before entering the credentials.
     *
     * @param username the username used to log in
     * @param password the password used to log in
     */
    public void login(String username, String password) {
        wait.until(ExpectedConditions.visibilityOf(usernameInput))
                .sendKeys(username);
        passwordInput.sendKeys(password);
        loginButton.click();
    }
}