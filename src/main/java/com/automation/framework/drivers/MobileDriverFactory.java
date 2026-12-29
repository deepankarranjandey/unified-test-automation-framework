package com.automation.framework.drivers;

import com.automation.framework.config.ConfigManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

/**
 * Factory for AppiumDriver supporting both Mobile Web (Chrome/Safari) and Native Apps
 * across Android (UiAutomator2) and iOS (XCUITest).
 */
public final class MobileDriverFactory {

    private static final Logger LOG = LogManager.getLogger(MobileDriverFactory.class);

    private MobileDriverFactory() {
    }

    public static AppiumDriver createDriver() {
        String platform = ConfigManager.get("mobile.platform").toLowerCase();
        URL serverUrl = parseServerUrl(ConfigManager.get("appium.server.url"));

        LOG.info("Initializing AppiumDriver for platform={} at {}", platform, serverUrl);

        return switch (platform) {
            case "android" -> createAndroidDriver(serverUrl);
            case "ios" -> createIosDriver(serverUrl);
            default -> throw new IllegalArgumentException("Unsupported mobile platform: " + platform);
        };
    }

    private static AppiumDriver createAndroidDriver(URL serverUrl) {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(ConfigManager.get("mobile.device.name"))
                .setPlatformVersion(ConfigManager.get("mobile.platform.version"))
                .setNewCommandTimeout(Duration.ofSeconds(120));

        String appPath = ConfigManager.get("mobile.app.path");
        String appPackage = ConfigManager.get("mobile.app.package");
        String appActivity = ConfigManager.get("mobile.app.activity");

        if (!appPath.isEmpty()) {
            options.setApp(appPath);
        } else if (!appPackage.isEmpty() && !appActivity.isEmpty()) {
            options.setAppPackage(appPackage).setAppActivity(appActivity);
        } else {
            options.withBrowserName(ConfigManager.get("mobile.browser.name"));
        }

        return new AndroidDriver(serverUrl, options);
    }

    private static AppiumDriver createIosDriver(URL serverUrl) {
        XCUITestOptions options = new XCUITestOptions()
                .setDeviceName(ConfigManager.get("mobile.device.name"))
                .setPlatformVersion(ConfigManager.get("mobile.platform.version"))
                .setNewCommandTimeout(Duration.ofSeconds(120));

        String appPath = ConfigManager.get("mobile.app.path");
        if (!appPath.isEmpty()) {
            options.setApp(appPath);
        } else {
            options.withBrowserName(ConfigManager.get("mobile.browser.name"));
        }

        return new IOSDriver(serverUrl, options);
    }

    private static URL parseServerUrl(String url) {
        try {
            return URI.create(url).toURL();
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid appium.server.url: " + url, e);
        }
    }
}
