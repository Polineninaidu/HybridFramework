package Stepdefinations;

import PageActivities.Pageelementsarea;
import UtilsActivities.ConfigReader;
import UtilsActivities.YamlUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import UtilsActivities.DriverFactory;

import java.util.Map;


public class HomeSteps {
    private WebDriver driver = DriverFactory.getDriver();

    @Given("the user opens the application")
    public void openApplication() {
        String url = ConfigReader.get("base.url");
        driver.get(url);
    }

    @Then("the page title should contain {string}")
    public void verifyTitle(String expected) throws InterruptedException {
        String title = driver.getTitle();
        Assert.assertTrue("Title didn't contain expected text", title.contains(expected));
        Map<String, String> data = YamlUtil.testdata("Login data","valid user");
        Thread.sleep(4000);
        Pageelementsarea.enterUsername(data.get("username"));
        Thread.sleep(4000);
        Pageelementsarea.Enterpassword(data.get("password"));



    }
}
