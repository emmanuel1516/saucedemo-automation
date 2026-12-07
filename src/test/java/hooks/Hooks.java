package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.testng.Reporter;
import utils.DriverFactory;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private static final Logger logger = LogManager.getLogger(Hooks.class);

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
