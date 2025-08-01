package UtilsActivities;

import com.applitools.eyes.BatchInfo;
import com.applitools.eyes.MatchLevel;
import com.applitools.eyes.RectangleSize;
import com.applitools.eyes.selenium.Eyes;
import com.applitools.eyes.selenium.fluent.Target;
import org.openqa.selenium.WebDriver;

public class ApplitoolsUtil {

    private static Eyes eyes;

    public static void initEyes() {
        if (eyes == null) {
            eyes = new Eyes();
            eyes.setApiKey("dlFfku48q33PgjP06XPTj7DoaWj8EtsgOUPkYjYD107p0110");
            eyes.setBatch(new BatchInfo("Healenium + Applitools Batch"));
            eyes.setMatchLevel(MatchLevel.STRICT);
        }
    }

    public static WebDriver openEyes(WebDriver driver, String appName, String testName) {
        initEyes(); // Make sure eyes is initialized
        if (!eyes.getIsOpen()) {
            return eyes.open(driver, appName, testName, new RectangleSize(1200, 800));
        }
        return driver;
    }

    public static void checkpoint(String checkpointName) {
        if (eyes != null && eyes.getIsOpen()) {
            eyes.check(checkpointName, Target.window().fully());
        }
    }

    public static void closeEyes() {
        if (eyes != null) {
            try {
                eyes.closeAsync();
            } finally {
                eyes.abortIfNotClosed();
                eyes = null; // Reset for future runs
            }
        }
    }
}
