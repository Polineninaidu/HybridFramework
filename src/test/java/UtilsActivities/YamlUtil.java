package UtilsActivities;

import org.yaml.snakeyaml.Yaml;
import org.openqa.selenium.By;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class YamlUtil {
    private static final Map<String, Object> locators;
    private static final Map<String, Object> testdata;

    static {
        Yaml yaml = new Yaml();
        try (
                InputStream locIn = Thread.currentThread()
                        .getContextClassLoader()
                        .getResourceAsStream("locater.yaml");
                InputStream dataIn = Thread.currentThread()
                        .getContextClassLoader()
                        .getResourceAsStream("testdata.yaml")
        ) {
            if (locIn == null || dataIn == null) {
                throw new RuntimeException(
                        "YAML files not found — ensure locater.yaml & testdata.yaml are in src/test/resources/"
                );
            }
            locators = yaml.load(locIn);
            testdata = yaml.load(dataIn);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML files", e);
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, String> locator(String page, String name) {
        Object pageObj = locators.get(page);
        if (!(pageObj instanceof Map)) {
            throw new RuntimeException("Page '" + page + "' not found in locater.yaml");
        }
        Object nameObj = ((Map<String, Object>) pageObj).get(name);
        if (!(nameObj instanceof Map)) {
            throw new RuntimeException("Locator '" + name + "' not found under page '" + page + "'");
        }
        return (Map<String, String>) nameObj;
    }

    @SuppressWarnings("unchecked")
    public static Map<String, String> testdata(String sheet, String key) {
        Object sheetObj = testdata.get(sheet);
        if (!(sheetObj instanceof Map)) {
            throw new RuntimeException("Sheet '" + sheet + "' not found in testdata.yaml");
        }
        Object keyObj = ((Map<String, Object>) sheetObj).get(key);
        if (!(keyObj instanceof Map)) {
            throw new RuntimeException("Key '" + key + "' not found under sheet '" + sheet + "'");
        }
        return (Map<String, String>) keyObj;
    }

    /**
     * Reusable locator accessor: fetches YAML entry and converts to By.
     * Example usage: By user = YamlUtil.getLocator("OrangeHRM", "username");
     */
    public static By getLocator(String page, String elementName) {
        Map<String, String> loc = locator(page, elementName);
        String type = loc.get("by").toLowerCase().trim();
        String value = loc.get("value");

        return switch (type) {
            case "id"               -> By.id(value);
            case "name"             -> By.name(value);
            case "xpath"            -> By.xpath(value);
            case "css", "cssselector"-> By.cssSelector(value);
            case "class", "classname"  -> By.className(value);
            case "tag", "tagname"      -> By.tagName(value);
            case "linktext"         -> By.linkText(value);
            case "partiallink", "partiallinktext" -> By.partialLinkText(value);
            default -> throw new IllegalArgumentException(
                    "Unknown locator type: '" + type + "' for element '" + elementName + "' on page '" + page + "'"
            );
        };
    }
    public static List<Map<String, String>> getTestDataList(String key) throws FileNotFoundException {
        Yaml yaml = new Yaml();

        // Load the testdata.yaml file
        InputStream inputStream = new FileInputStream("src/test/resources/testdata.yaml");

        // Parse the YAML file into a Map
        Map<String, Object> obj = yaml.load(inputStream);

        // Retrieve the specific list based on the key
        Object data = obj.get(key);

        if (data instanceof List<?>) {
            try {
                return (List<Map<String, String>>) data;
            } catch (ClassCastException e) {
                throw new IllegalArgumentException("Invalid data format in YAML under key: " + key);
            }
        } else {
            throw new IllegalArgumentException("No list found under the key: " + key);
        }
    }

    /**
     *
     * @Developed by harish for without index in testdata.YAML
     * @param key
     * @return
     * @throws FileNotFoundException
     */
    public static Map<String, String> getTestDataMap(String key) throws FileNotFoundException {
        Yaml yaml = new Yaml();
        InputStream inputStream = new FileInputStream("src/test/resources/SingleTestData.yaml");
        Map<String, Object> obj = yaml.load(inputStream);

        Object data = obj.get(key);

        if (data instanceof Map<?, ?>) {
            try {
                return (Map<String, String>) data;
            } catch (ClassCastException e) {
                throw new IllegalArgumentException("Invalid format in YAML under key: " + key);
            }
        } else {
            throw new IllegalArgumentException("No map found under the key: " + key);
        }
    }

    public static String getValue(String section, String key) {
        try {
            Map<String, String> dataMap = YamlUtil.getTestDataMap(section);
            if (!dataMap.containsKey(key)) {
                throw new RuntimeException("Key '" + key + "' not found under section: " + section);
            }
            return dataMap.get(key);
        } catch (Exception e) {
            throw new RuntimeException("Error fetching value for key: " + key, e);
        }
    }


}
