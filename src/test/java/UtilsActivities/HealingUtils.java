package UtilsActivities;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import UtilsActivities.DriverFactory;

public class HealingUtils {

    /**
     * Attempts to find an element using SelfHealingDriver.
     * If healing/failure occurs, captures a screenshot for diagnostics.
     */
    public static WebElement healNow(By locator) {
        SelfHealingDriver driver = DriverFactory.getHealingDriver();
        try {
            return driver.findElement(locator); // automatic healing inside Healenium
        } catch (Exception e) {
            // Capture a screenshot upon healing or failure
            DriverFactory.captureHealingScreenshot(locator.toString());
            throw e; // rethrow to let the test framework know the element was not found/healed
        }
    }
}
