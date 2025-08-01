package RunnerActivities;

import ReusablemethodsFactory.FactoryMethods;
import UtilsActivities.ConfigReader;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import java.util.logging.Logger;

/**
 * TestRunner - Developed By Harish Polineni - with ConfigReader File.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = {ConfigReader.VALIDATE_FEATURE},
        glue = {ConfigReader.GLUE_PATH, ConfigReader.GLUE_PATHHooks},
        plugin = {
                ConfigReader.PluginAction,
                ConfigReader.ExtentCucumberadapter,
                ConfigReader.JsonAdaperPlugin,
                ConfigReader.HtmlPlugin
        },
        monochrome = true,
        publish = true
)
/**
 * Developed By Harish Polineni
 */
public class TestRunner extends FactoryMethods {

    private static final Logger LOGGER = Logger.getLogger(TestRunner.class.getName());

    static {
        System.setProperty("heal-enabled", "true");
        System.setProperty("cucumber.options", "--strict");
        LOGGER.info("Test Execution Started");
        LOGGER.info("Healing enabled: " + System.getProperty("heal-enabled"));
    }

    @BeforeClass
    public static void globalSetup() {
        LOGGER.info("Initializing global resources before executing feature files...");
    }
    @AfterClass
    public static void globalcleanUpClass(){
        LOGGER.info("Execution completed framework in good position now please navigate to the reports");

    }
}
