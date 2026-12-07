package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Integrates Cucumber with TestNG to execute the Gherkin scenarios.
 *
 * Configures the feature file location, step definitions, hooks
 * and reporting plugins.
 *
 * Parallel browser execution is managed through the testng.xml
 * configuration file.
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"steps", "hooks"},
        plugin = {
                "pretty",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        }
)
public class TestRunner extends AbstractTestNGCucumberTests {

}