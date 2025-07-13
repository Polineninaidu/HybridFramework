package UtilsActivities;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WrapsDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import UtilsActivities.DriverFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class Hooks {
    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void beforeScenario() {
        log.info("=== Starting Scenario ===");
        DriverFactory.getDriver();
    }
    @After
    public static void afterScenario(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        if (driver instanceof WrapsDriver) {
            WebDriver underlying = ((WrapsDriver) driver).getWrappedDriver();
            if (underlying instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) underlying).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "screenshot");
            }
        }
        DriverFactory.quitDriver();
    }
    @AfterStep
    public void addScreenshot(Scenario scenario) {
        byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "screenshot-" + System.currentTimeMillis());
    }





}
