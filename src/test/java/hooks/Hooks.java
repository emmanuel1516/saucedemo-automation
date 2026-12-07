package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

public class Hooks {

    private WebDriver driver;

    @Before
    public void setUp() {
        DriverFactory.initializeDriver("chrome");
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
