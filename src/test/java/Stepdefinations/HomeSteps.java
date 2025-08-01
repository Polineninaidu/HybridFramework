package Stepdefinations;
import PageActivities.Pageelementsarea;
import UtilsActivities.ApplitoolsUtil;
import UtilsActivities.YamlUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class HomeSteps {

    List<Map<String, String>> LoginDataList;
    static Map<String, String> data;
    static Map<String, String> dataNew;
   public static Logger logger = Logger.getLogger(HomeSteps.class.getName());

    @Given("the user opens the application")
    public void openApplication() throws InterruptedException {
        logger.info("Browser is getting opened");
    }

    @Then("the user fills the form with data index {int}")
    public void verifyTitle(int index) throws InterruptedException, FileNotFoundException {
        LoginDataList = YamlUtil.getTestDataList("LoginData");
        data = LoginDataList.get(index);
        Pageelementsarea.enterUsername(data.get("title"));
        Pageelementsarea.Enterpassword(data.get("Firstname"));
        Pageelementsarea.entermiddilename(data.get("MiddleInitial"));
        Pageelementsarea.enterLastname(data.get("Lastname"));
    }
    @When("Enter User ID")
    public void enterUserID() throws FileNotFoundException {
        Pageelementsarea.enterUserID(String.valueOf(data.get("UserData")));
    }
    @When("User enter verification code")
    public void enterverificationCode() throws FileNotFoundException {
        Pageelementsarea.enterVerificationCode(YamlUtil.getValue("OrangeHRM","Card Verification Code"));
    }

}
