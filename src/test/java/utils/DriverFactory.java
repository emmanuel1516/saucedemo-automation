package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;

/**
 * Manages the creation and lifecycle of WebDriver instances.
 * Uses the Simple Factory pattern to support different browsers
 * and ThreadLocal to isolate browser sessions during parallel execution.
 */
public class DriverFactory {

    /**
     * Stores a separate WebDriver instance for each execution thread.
     */
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /**
     * Creates a WebDriver instance for the specified browser.
     *
     * @param browser the browser name (chrome or firefox)
     * @return a new WebDriver instance
     * @throws IllegalArgumentException if the browser is not supported
     */
    public static WebDriver createDriver(String browser) {
        switch (browser.toLowerCase()) {
            case "chrome":
                ChromeOptions options = new ChromeOptions();

                // Disable password manager features to prevent pop-ups
                // from interfering with test execution.
                Map<String, Object> prefs = new HashMap<>();
                prefs.put("credentials_enable_service", false);
                prefs.put("profile.password_manager_enabled", false);
                prefs.put("profile.password_manager_leak_detection", false);

                options.setExperimentalOption("prefs", prefs);

                return new ChromeDriver(options);

            case "firefox":
                return new FirefoxDriver();

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }

    /**
     * Initializes and stores a WebDriver instance for the current thread.
     *
     * @param browser the browser to initialize
     * @throws IllegalArgumentException if the browser is not supported
     */
    public static void initializeDriver(String browser) {
        driver.set(createDriver(browser));
    }

    /**
     * Retrieves the WebDriver instance associated with the current thread.
     *
     * @return the current WebDriver instance, or null if not initialized
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Closes the browser session and removes the WebDriver reference
     * from the current thread.
     *
     * The reference is removed even if closing the browser fails.
     */
    public static void quitDriver() {
        try {
            if (driver.get() != null) {
                driver.get().quit();
            }
        } finally {
            driver.remove();
        }
    }
}