package UtilsActivities;

import org.yaml.snakeyaml.Yaml;
import org.openqa.selenium.By;

import java.io.InputStream;
import java.util.Map;

public class YamlUtil {
    private static final Map<String, Object> locators;
    private static final Map<String, Object> testdata;

    static {
        Yaml yaml = new Yaml();
        try (
                InputStream locIn = Thread.currentThread()
                        .getContextClassLoader()
                        .getResourceAsStream("locater.yml");
                InputStream dataIn = Thread.currentThread()
                        .getContextClassLoader()
                        .getResourceAsStream("testdata.yml")
        ) {
            if (locIn == null || dataIn == null) {
                throw new RuntimeException(
                        "YAML files not found — ensure locater.yml & testdata.yml are in src/test/resources/"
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
            throw new RuntimeException("Page '" + page + "' not found in locater.yml");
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
            throw new RuntimeException("Sheet '" + sheet + "' not found in testdata.yml");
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
}
