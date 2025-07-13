package PageActivities;

import UtilsActivities.HealingUtils;
import UtilsActivities.YamlUtil;
import org.openqa.selenium.By;

public class Pageelementsarea {

    public static By usernameField() {
        var loc = YamlUtil.locator("OrangeHRM", "username");
        String type = loc.get("by").toLowerCase();
        String val  = loc.get("value");

        return switch (type) {
            case "id"     -> By.id(val);
            case "name"   -> By.name(val);
            case "xpath"  -> By.xpath(val);
            case "css"    -> By.cssSelector(val);
            default       -> throw new IllegalArgumentException("Unknown locator type: " + type);
        };
    }

    public static void enterUsername(String username) {
        HealingUtils.healNow(usernameField()).sendKeys(username);
    }
    public static By Password(){
        return YamlUtil.getLocator("OrangeHRM","passwordField");

    }
    public static void Enterpassword(String passwordField){
        HealingUtils.healNow(Password()).sendKeys(passwordField);
    }
}
