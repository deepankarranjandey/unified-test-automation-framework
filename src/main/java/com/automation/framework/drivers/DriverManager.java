package com.automation.framework.drivers;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebDriver;

/**
 * Thread-safe holder for WebDriver and AppiumDriver instances to support parallel TestNG execution.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static AppiumDriver getAppiumDriver() {
        WebDriver driver = DRIVER.get();
        if (driver instanceof AppiumDriver appiumDriver) {
            return appiumDriver;
        }
        throw new IllegalStateException("Current thread driver is not an AppiumDriver instance");
    }

    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
