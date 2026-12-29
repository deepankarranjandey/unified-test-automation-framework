package com.automation.tests.base;

import com.automation.framework.config.ConfigManager;
import com.automation.framework.drivers.DriverManager;
import com.automation.framework.drivers.MobileDriverFactory;
import com.automation.framework.listeners.TestListener;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * Base class for Appium mobile tests (Mobile Web and Native App).
 */
@Listeners(TestListener.class)
public abstract class BaseMobileTest {

    @BeforeMethod(alwaysRun = true)
    public void setUpMobile() {
        AppiumDriver driver = MobileDriverFactory.createDriver();
        DriverManager.setDriver(driver);
        if (ConfigManager.get("mobile.app.path").isEmpty() && ConfigManager.get("mobile.app.package").isEmpty()) {
            driver.get(ConfigManager.get("base.url"));
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownMobile() {
        DriverManager.quitDriver();
    }

    protected AppiumDriver appiumDriver() {
        return DriverManager.getAppiumDriver();
    }
}
