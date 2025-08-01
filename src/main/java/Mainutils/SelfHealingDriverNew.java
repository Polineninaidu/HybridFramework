package Mainutils;

import com.epam.healenium.SelfHealingDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelfHealingDriverNew {

    private static SelfHealingDriver selfHealingDriver;

    public static WebDriver getDriver() {
        if (selfHealingDriver == null) {
            WebDriverManager.chromedriver().setup();
            WebDriver delegate = new ChromeDriver();

            // Fix: Correct way to create SelfHealingDriver
            selfHealingDriver = SelfHealingDriver.create(delegate);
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
