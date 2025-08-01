
package UtilsActivities;


import com.applitools.eyes.selenium.Eyes;
import com.epam.healenium.SelfHealingDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Disabled;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.Actions;
import java.util.Set;

public class DriverFactory {
    private static SelfHealingDriver driver;
    private static Eyes eyes;
    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> rawDriver = new ThreadLocal<>();
    private static final ThreadLocal<SelfHealingDriver> healedDriver = new ThreadLocal<>();
    private static final ThreadLocal<WebDriver> applitoolsDriver = new ThreadLocal<>();

    /**
     * Developed by harish polineni - Helenium Get Driver
     * @return
     */
    public static WebDriver getDriver() {
        if (healedDriver.get() == null) initDriver();
        return healedDriver.get();
    }

    /**
     * Developed By Harish Polineni - Selfhealing driver instance
     * @return
     */
    public static SelfHealingDriver getHealingDriver() {
        if (healedDriver.get() == null) initDriver();
        return healedDriver.get();
    }

    /**
     * Developed by harish Polineni - helenium initdriver
     */
    private static void initDriver() {
        String browser = ConfigReader.get("browser");
        long wait = Long.parseLong(ConfigReader.get("implicit.wait"));
        log.info("Launching browser='{}', healing=true", browser);

        WebDriver delegate;
        if ("firefox".equalsIgnoreCase(browser)) {
            WebDriverManager.firefoxdriver().setup();
            delegate = new FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            delegate = new ChromeDriver();
        }

        rawDriver.set(delegate);
        SelfHealingDriver restore = SelfHealingDriver.create(delegate);
        restore.manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));
        restore.manage().window().maximize();
        healedDriver.set(restore);

        log.info("Initialized with Healenium.");
    }

    /**
     * Developed by Harish Polineni - Helenium quite driver
     */
    public static void quitDriver() {
        SelfHealingDriver heal = healedDriver.get();
        if (heal != null) {
            heal.quit();
            healedDriver.remove();
            rawDriver.remove();
        }
    }

    /**
     * Developed By Harish Polineni - Helenium Screenshot
     * @param context
     */
    public static void captureHealingScreenshot(String context) {
        try {
            WebDriver driver = rawDriver.get();
            if (!(driver instanceof TakesScreenshot)) {
                log.warn("Driver can't take screenshot");
                return;
            }
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String safeName = context.replaceAll("[^a-zA-Z0-9]", "_");
            Path dest = Path.of("C:\\Users\\Harish Naidu\\Downloads\\Hybrid\\infra\\Screenshots", safeName + "_" + System.currentTimeMillis() + ".png");
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest);
            log.info("Saved healing screenshot: {}", dest);
        } catch (Exception e) {
            log.warn("Failed to capture healing screenshot", e);
        }
    }

    /**
     * Developed By Harish Polineni - Get Driver instance for Helenium
     * @return
     */
    public static SelfHealingDriver getDriverNew() {
        if (healedDriver.get() == null) {
            WebDriverManager.chromedriver().setup();
            WebDriver originalDriver = new ChromeDriver();
            originalDriver.manage().window().maximize();
            SelfHealingDriver selfHealingDriver = SelfHealingDriver.create(originalDriver);
            healedDriver.set(selfHealingDriver);
        }
        return healedDriver.get();
    }

    /**
     * Developed By Harish Polineni - Helenium Implicit wait
     * @param driver
     * @param seconds
     */
    public static void setImplicitWait(SelfHealingDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    /**
     * Developed By Harish Polineni - Helenium wait for element visable wait
     * @param driver
     * @param locator
     * @param timeout
     * @return
     */
    public static WebElement waitForElementVisible(SelfHealingDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Developed By Harish Polineni - Helenium wait for element visable clickbale
     * @param driver
     * @param locator
     * @param timeout
     * @return
     */
    public static WebElement waitForElementClickable(SelfHealingDriver driver, By locator, int timeout) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Developed by Harish Polineni - Helenium Move to element
     * @param driver
     * @param element
     */
    public static void moveToElement(SelfHealingDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Developed by Harish Polineni - Helenium Double click
     * @param driver
     * @param element
     */
    public static void doubleClick(SelfHealingDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.doubleClick(element).perform();
    }

    /**
     * Developed By Harish Polineni - Helenium right click
     * @param driver
     * @param element
     */
    public static void rightClick(SelfHealingDriver driver, WebElement element) {
        Actions actions = new Actions(driver);
        actions.contextClick(element).perform();
    }

    /**
     * Developed By Harish Polineni - Helenium Scroll down
     * @param driver
     * @param pixels
     */
    public static void scrollDown(SelfHealingDriver driver, int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0," + pixels + ")");
    }

    /**
     * Developed by harish polineni - Helenium scroll Up
     * @param driver
     * @param pixels
     */
    public static void scrollUp(SelfHealingDriver driver, int pixels) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,-" + pixels + ")");
    }

    /**
     * Developed By harish polineni - Helenium scroll to element
     * @param driver
     * @param element
     */
    public static void scrollToElement(SelfHealingDriver driver, WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Developed by harish polineni - Helenium Switch to new window
     * @param driver
     */
    public static void switchToNewWindow(SelfHealingDriver driver) {
        String parent = driver.getWindowHandle();
        Set<String> allHandles = driver.getWindowHandles();
        for (String handle : allHandles) {
            if (!handle.equals(parent)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    /**
     * Developed by harish polineni- Helenium Switch to parent window
     * @param driver
     * @param parentHandle
     */
    public static void switchToParentWindow(SelfHealingDriver driver, String parentHandle) {
        driver.switchTo().window(parentHandle);
    }

    /**
     * Developed by Harish polinenei - Helenium get current window handile
     * @param driver
     * @return
     */
    public static String getCurrentWindowHandle(SelfHealingDriver driver) {
        return driver.getWindowHandle();
    }

}

