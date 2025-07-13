package UtilsActivities;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
        private static Properties properties = new Properties();
        private static final String CONFIG_PATH = "src/test/resources/config.properties";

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

