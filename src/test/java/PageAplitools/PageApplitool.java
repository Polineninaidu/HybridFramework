package PageAplitools;

import Mainutils.ApplitoolsUtil;
import UtilsActivities.YamlUtil;
import org.openqa.selenium.By;

public class PageApplitool {
    public static By UserId(){
        return YamlUtil.getLocator("Robo form","Credit Card Number");
    }
    public static void EnterUserID(String UserID){
        ApplitoolsUtil.Findlocater(UserId()).sendKeys(UserID);
    }
    public static By UserName(){
        return YamlUtil.getLocator("Robo form","Username");
    }
    public static void EnterUsername(String username){
        ApplitoolsUtil.Findlocater(UserName()).sendKeys(username);
    }
    public static By Password(){
        return YamlUtil.getLocator("Robo form","Password");
    }
    public static void EnterPassword(String password){
        ApplitoolsUtil.Findlocater(Password()).sendKeys(password);
    }
}
