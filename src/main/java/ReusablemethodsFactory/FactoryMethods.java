package ReusablemethodsFactory;

import com.epam.healenium.SelfHealingDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class FactoryMethods {
    /**
      @Developed By Harish Polineni
     */
    public static WebElement waitForElementVisible(SelfHealingDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    /**
     * @Developed by harish Polineni
     */
    public static WebElement waitForElementClickable(SelfHealingDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    /**
     * @Developed by harish Polineni
     */
    public static WebElement waitForPresence(SelfHealingDriver driver, By locator, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    /**
     * @Developed by Harish Polineni
     */
    public static void selectByVisibleText(SelfHealingDriver driver, By locator, String visibleText) {
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }
    /**
     * Developed by Harish Polineni
     */
    public static void selectByIndex(SelfHealingDriver driver, By locator, int index) {
        WebElement dropdown = driver.findElement(locator);
        Select select = new Select(dropdown);
        select.selectByIndex(index);
    }
    /**
     * @Developed by harish polineni
     */
    public static void switchToFrame(SelfHealingDriver driver, By frameLocator) {
        WebElement frameElement = driver.findElement(frameLocator);
        driver.switchTo().frame(frameElement);
    }
    /**
     * @Developed by harish polineni
     */
    public static void switchToFrame(SelfHealingDriver driver, int index) {
        driver.switchTo().frame(index);
    }
    /**
     * @Developed by harish polineni
     */
    public static void switchToFrame(SelfHealingDriver driver, String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }
    /**
     * Developed by harish polineni
     */
    public static void switchToDefaultContent(SelfHealingDriver driver) {
        driver.switchTo().defaultContent();
    }
    /**
     * @Developed by Harish Polineni
     */
    public static void switchToParentFrame(SelfHealingDriver driver) {
        driver.switchTo().parentFrame();
    }
    /***
     * @Developed by harish polineni
     */
    public static void performAction(SelfHealingDriver driver, String actionType, By primary, By secondary) {
        Actions actions = new Actions(driver);
        WebElement primaryElement = (primary != null) ? driver.findElement(primary) : null;
        WebElement secondaryElement = (secondary != null) ? driver.findElement(secondary) : null;

        switch (actionType.toLowerCase()) {
            case "hover":
                actions.moveToElement(primaryElement).perform();
                break;
            case "rightclick":
                actions.contextClick(primaryElement).perform();
                break;
            case "doubleclick":
                actions.doubleClick(primaryElement).perform();
                break;
            case "clickandhold":
                actions.clickAndHold(primaryElement).perform();
                break;
            case "release":
                actions.release().perform();
                break;
            case "draganddrop":
                if (primaryElement != null && secondaryElement != null) {
                    actions.dragAndDrop(primaryElement, secondaryElement).perform();
                } else {
                    throw new IllegalArgumentException("Both source and target elements are required for dragAndDrop.");
                }
                break;
            default:
                throw new IllegalArgumentException("Unsupported action type: " + actionType);
        }
    }
    /**
     * @Developed by harish polineni
     */
    public static void scrollByPixels(SelfHealingDriver driver, int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(arguments[0], arguments[1]);", x, y);
    }
    /**
     * @Developed by harish polineni
     */
    public static void scrollToElement(SelfHealingDriver driver, By locator) {
        WebElement element = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }
    /**
     * @Developed by harish polineni
     */
    public static void scrollToBottom(SelfHealingDriver driver) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }
}


