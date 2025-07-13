package UtilsActivities;

import com.epam.healenium.SelfHealingDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

public class DriverFactory {
    private static final Logger log = LoggerFactory.getLogger(DriverFactory.class);
    private static final ThreadLocal<WebDriver> rawDriver = new ThreadLocal<>();
    private static final ThreadLocal<SelfHealingDriver> healedDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (healedDriver.get() == null) initDriver();
        return healedDriver.get();
    }

    public static SelfHealingDriver getHealingDriver() {
        if (healedDriver.get() == null) initDriver();
        return healedDriver.get();
    }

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

    public static void quitDriver() {
        SelfHealingDriver heal = healedDriver.get();
        if (heal != null) {
            heal.quit();
            healedDriver.remove();
            rawDriver.remove();
        }
    }

    public static void captureHealingScreenshot(String context) {
        try {
            WebDriver driver = rawDriver.get();
            if (!(driver instanceof TakesScreenshot)) {
                log.warn("Driver can't take screenshot");
                return;
            }
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String safeName = context.replaceAll("[^a-zA-Z0-9]", "_");
            Path dest = Path.of("target/healing-screens", safeName + "_" + System.currentTimeMillis() + ".png");
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest);
            log.info("Saved healing screenshot: {}", dest);
        } catch (Exception e) {
            log.warn("Failed to capture healing screenshot", e);
        }
    }
}
