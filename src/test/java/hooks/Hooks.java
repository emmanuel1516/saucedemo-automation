package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.testng.Reporter;
import utils.DriverFactory;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Manages the setup and teardown of Cucumber scenarios.
 * Handles browser initialization, execution logging,
 * browser information attachments and resource cleanup.
 */
public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

    /**
     * Initializes the WebDriver before each scenario.
     * Retrieves the browser from the TestNG configuration,
     * using Chrome as the default if no browser is specified.
     *
     * Attaches the browser name to the scenario for reporting purposes.
     *
     * @param scenario the Cucumber scenario about to be executed
     */
    @Before
    public void setUp(Scenario scenario) {
        String browserParameter = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        final String browser = browserParameter == null
                ? "chrome"
                : browserParameter;

        logger.info("Starting scenario: {}", scenario.getName());
        logger.info("Initializing browser: {}", browser);

        DriverFactory.initializeDriver(browser);

        scenario.attach(browser, "text/plain", "Browser");

        logger.info("WebDriver initialized successfully");
    }

    /**
     * Logs the scenario result and closes the WebDriver after execution.
     * Browser cleanup is performed regardless of the scenario result.
     *
     * @param scenario the Cucumber scenario that has finished execution
     */
    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                logger.error("Scenario failed: {}", scenario.getName());
            } else {
                logger.info("Scenario finished: {} - {}",
                        scenario.getName(), scenario.getStatus());
            }
        } finally {
            DriverFactory.quitDriver();
            logger.info("WebDriver closed");
        }
    }
}