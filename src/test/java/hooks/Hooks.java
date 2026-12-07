package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.testng.Reporter;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void setUp() {
        String browser = Reporter.getCurrentTestResult()
                .getTestContext()
                .getCurrentXmlTest()
                .getParameter("browser");

        if (browser == null) {
            browser = "chrome";
        }

        DriverFactory.initializeDriver(browser);
        System.out.println("Browser: " + browser);
        System.out.println("Driver: " + DriverFactory.getDriver().getClass().getSimpleName());
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
