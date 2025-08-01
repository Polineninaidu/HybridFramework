package UtilsActivities;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HealingUtils {

    /**
     * Attempts to find an element using SelfHealingDriver.
     * If healing or failure occurs, captures a screenshot for diagnostics.
     */
    public static WebElement healNow(By locator) {
        SelfHealingDriver driver = DriverFactory.getDriverNew(); // Reuse shared thread-local driver
        try {
            WebElement element = driver.findElement(locator);
            System.out.println("[HealingUtils] Element found: " + locator.toString());
            return element;
        } catch (Exception e) {
            System.err.println("[HealingUtils] Healing failed: " + locator.toString());
            DriverFactory.captureHealingScreenshot(locator.toString());
            throw e;
        }
    }

}
