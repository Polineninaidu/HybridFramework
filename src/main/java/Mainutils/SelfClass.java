package Mainutils;

import com.epam.healenium.SelfHealingDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelfClass {
    private static SelfHealingDriver selfHealingDriver;

    // Private constructor to prevent external instantiation
    private SelfClass() {}

    public static SelfHealingDriver getDriver() {
        if (selfHealingDriver == null) {
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            selfHealingDriver = SelfHealingDriver.create(driver);
        }
        return selfHealingDriver;
    }

    public static void quitDriver() {
        if (selfHealingDriver != null) {
            selfHealingDriver.quit();
            selfHealingDriver = null;
        }
    }
}
