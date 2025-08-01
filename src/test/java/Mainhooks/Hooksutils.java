package Mainhooks;

import UtilsActivities.ApplitoolsUtil;
import UtilsActivities.ConfigReader;
import UtilsActivities.DriverFactory;
import UtilsActivities.LogUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.logging.Logger;

public class Hooksutils {
    public static ThreadLocal<WebDriver> visualDriver = new ThreadLocal<>();
    public static Logger logger = Logger.getLogger(Hooksutils.class.getName());

    @Before
    public void Browseropen() {
         String Url = Mainutils.ConfigReader.get("base.url");
         DriverFactory.getDriverNew().get(Url);
        //LogUtil.logInfo("Executing");
        //Mainutils.ApplitoolsUtil.initReport();
    }

    @After
    public void quit() {
         DriverFactory.quitDriver();
        //Mainutils.ApplitoolsUtil.flushReport();
        //Mainutils.ApplitoolsUtil.close();
        LogUtil.logInfo("Class closing");
    }
}
