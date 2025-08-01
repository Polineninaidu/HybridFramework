package AppliStepdefinations;

import Mainutils.ApplitoolsUtil;
import PageAplitools.PageApplitool;
import UtilsActivities.ConfigReader;
import UtilsActivities.YamlUtil;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

public class AppliSteps {
    List<Map<String, String>> LoginDataList;
    static Map<String, String> data;
    @When("Testing on visual")
    public void OpenBrowser() throws FileNotFoundException {
      String url = ConfigReader.get("orange.url");
      ApplitoolsUtil.launchApp(url);
      ApplitoolsUtil.setImplicitWait(39);
      ApplitoolsUtil.checkPoint("Browser is opened");
      ApplitoolsUtil.createTest("Regression Testing");
      ApplitoolsUtil.logInfo("Browser is opened");
      PageApplitool.EnterUsername(YamlUtil.getValue("OrangeHRM","Username"));
      ApplitoolsUtil.attachScreenshot("Screenshot added", ApplitoolsUtil.getDriver(),"Loginclick");
      ApplitoolsUtil.checkPoint("Username entered successfully");
      PageApplitool.EnterPassword(YamlUtil.getValue("OrangeHRM","Password"));
      ApplitoolsUtil.attachScreenshot("Password added successfully",ApplitoolsUtil.getDriver(),"Username");
      ApplitoolsUtil.checkPoint("Password entered successfully");

    }
}