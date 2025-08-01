package UtilsActivities;

import org.junit.jupiter.api.Disabled;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;
@Disabled
public class ConfigReader {
        private static Properties properties = new Properties();
        private static final String CONFIG_PATH = "src/test/resources/config.properties";
        public static final String VALIDATE_FEATURE = "src/test/resources/features/Validate.feature";
        public static final String GLUE_PATH = "Stepdefinations";
        public static final String GLUE_PATHHooks = "Mainhooks";
        public static final String PluginAction = "pretty";
        public static final String ExtentCucumberadapter = "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:";
        public static final String JsonAdaperPlugin = "json:target/cucumber-report/cucumber.json";
        public static final String HtmlPlugin =  "html:target/cucumber-report/cucumber.html";
    static {
            try (BufferedReader reader = new BufferedReader(new FileReader(CONFIG_PATH))) {
                properties.load(reader);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config file at " + CONFIG_PATH, e);
            }
        }

        public static String get(String key) {
            String value = properties.getProperty(key);
            if (value == null) {
                throw new RuntimeException("Property '" + key + "' not found in config file.");
            }
            return value;
        }
    }

