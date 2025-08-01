package PageActivities;

import UtilsActivities.HealingUtils;
import UtilsActivities.YamlUtil;
import org.openqa.selenium.By;

public class Pageelementsarea {

    public static By usernameField() {
        var loc = YamlUtil.locator("Robo form", "title");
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

    public static void enterUsername(String title) {

        HealingUtils.healNow(usernameField()).sendKeys(title);
    }
    public static By Password(){
        return YamlUtil.getLocator("Robo form","Firstname");

    }
    public static void Enterpassword(String Firstname){

        HealingUtils.healNow(Password()).sendKeys(Firstname);
    }
    public static By Middilename(){

        return YamlUtil.getLocator("Robo form","Middle Initial");
    }
    public static void entermiddilename(String Middlename){

        HealingUtils.healNow(Middilename()).sendKeys(Middlename);
    }
    public static By Lastname(){
        return YamlUtil.getLocator("Robo form","Last Name");
    }
    public static void enterLastname(String Lastname){
        HealingUtils.healNow(Lastname()).sendKeys(Lastname);
    }
    public static By UserID(){
        return YamlUtil.getLocator("Robo form","User ID");
    }
    public static void enterUserID(String UserID){
        HealingUtils.healNow(UserID()).sendKeys(UserID);
    }
    public static By CreditCardNumber(){
        return YamlUtil.getLocator("Robo form","Credit Card Number");
    }
    public static void EntercreditNumber(String CreditNumber){
        //EyesDriverFactory.findWithEyes(CreditCardNumber()).sendKeys(CreditNumber);

    }
    public static By VerificationCode(){
        return YamlUtil.getLocator("Robo form", "Card Verification Code");
    }
    public static void enterVerificationCode(String VerificationCode){
        HealingUtils.healNow(VerificationCode()).sendKeys();
    }

}
