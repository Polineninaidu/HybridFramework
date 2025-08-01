package Mainutils;

import com.applitools.eyes.RectangleSize;
import com.applitools.eyes.selenium.Eyes;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Set;



public class ApplitoolsUtil {

    private static WebDriver driver;
    private static Eyes eyes;
    //private static final String REPORT_FOLDER = "C:\\Users\\Harish Naidu\\Downloads\\Hybrid\\ExtentReports\\screenshots";
    //private static final String REPORT_FILE = REPORT_FOLDER + "\\ExtentReport.html";
    private static ExtentReports extent;
    private static ExtentTest test;
    public static final String REPORT_FOLDER = "target/Extentflow";

    // -------------------- Driver + Eyes Setup ---------------------
    public static void launchApp(String url) {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();
            WebDriver chromeDriver = new ChromeDriver();

            eyes = new Eyes();
            eyes.setApiKey("dlFfku48q33PgjP06XPTj7DoaWj8EtsgOUPkYjYD107p0110"); // Use env var ideally

            driver = eyes.open(chromeDriver, "Robo Form", "Regression Testing", new RectangleSize(1280, 800));
            driver.manage().window().maximize();
        }
        driver.get(url);
    }

    public static WebElement Findlocater(By locater) {
        return driver.findElement(locater);
    }

    public static void checkPoint(String label) {
        if (eyes != null) {
            eyes.checkWindow(label);
        }
    }

    public static void close() {
        if (eyes != null) eyes.closeAsync();
        if (driver != null) driver.quit();
        abortIfNotClosed();
    }

    private static void abortIfNotClosed() {
        if (eyes != null) eyes.abortIfNotClosed();
    }

    // -------------------- Reusable Utilities ---------------------

    // ✅ 1. Implicit Wait Setup
    public static void setImplicitWait(int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    // ✅ 2. Explicit Wait - Wait for visibility
    public static WebElement waitForElementVisible(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ✅ 3. Click with wait
    public static void safeClick(By locator, int waitSeconds) {
        WebElement element = waitForElementVisible(locator, waitSeconds);
        element.click();
    }

    // ✅ 4. Actions: hover, double click, right click
    public static void hoverOverElement(By locator) {
        WebElement element = driver.findElement(locator);
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    public static void doubleClick(By locator) {
        WebElement element = driver.findElement(locator);
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    public static void rightClick(By locator) {
        WebElement element = driver.findElement(locator);
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    // ✅ 5. Window handling
    public static void switchToChildWindow() {
        String parent = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parent)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public static void switchToParentWindow() {
        String parent = driver.getWindowHandles().iterator().next();
        driver.switchTo().window(parent);
    }

    // ✅ Getter if needed elsewhere
    public static WebDriver getDriver() {
        return driver;
    }

    public static void initReport() {
        if (extent == null) {
            new File(REPORT_FOLDER).mkdirs();

            ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter(REPORT_FOLDER);
            htmlReporter.config().setDocumentTitle("BDD Hybrid Automation Report");
            htmlReporter.config().setReportName("Selenium + Applitools Test");
            htmlReporter.config().setTheme(Theme.DARK);

            extent = new ExtentReports();
            extent.attachReporter(htmlReporter);
            extent.setSystemInfo("Framework", "Hybrid BDD");
            extent.setSystemInfo("Author", "Harish Naidu");
            extent.setSystemInfo("Testing Type","Smoke Testing");
            extent.setSystemInfo("Browser", "Chrome");
        }
    }
    public static ExtentTest createTest(String testName) {
        test = extent.createTest(testName);
        return test;
    }

    public static void logPass(String message) {
        test.pass(message);
    }

    public static void logFail(String message) {
        test.fail(message);
    }

    public static void logInfo(String message) {
        test.info(message);
    }

    public static void attachScreenshot(String message, WebDriver driver, String screenshotName) {
        try {
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = "screenshot_" + screenshotName + "_" + timeStamp + ".png";
            String fullPath = REPORT_FOLDER + "/" + fileName;

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(fullPath);
            FileUtils.copyFile(src, dest);

            // 👇👇 This is important: just pass the filename
            test.info(message, MediaEntityBuilder.createScreenCaptureFromPath(fileName).build());

        } catch (IOException e) {
            e.printStackTrace();
            test.fail("❌ Screenshot failed: " + e.getMessage());
        }
    }



    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }



}
