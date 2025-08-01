package UtilsActivities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LogUtil {

    // ANSI colors
    private static  String RESET = "\u001B[0m";
    public static String GREEN = "\u001B[32m";
    private static  String BLUE = "\u001B[34m";
    private static  String RED = "\u001B[31m";

    private static final Logger logger = LogManager.getLogger(LogUtil.class);

    public static void logInfo(String message) {
        logger.info(GREEN + message + RESET);
    }

    public static void logDebug(String message) {
        logger.debug(BLUE + message + RESET);
    }

    public static void logError(String message) {
        logger.error(RED + message + RESET);
    }

    // Optional: Log with exception
    public static void logError(String message, Throwable t) {
        logger.error(RED + message + RESET, t);
    }
}
