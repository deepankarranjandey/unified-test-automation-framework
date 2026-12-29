package com.automation.tests.base;

import com.automation.framework.config.ConfigManager;
import com.automation.framework.drivers.DriverManager;
import com.automation.framework.drivers.WebDriverFactory;
import com.automation.framework.listeners.TestListener;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * Base class for Selenium WebDriver tests managing driver lifecycle per test method.
 */
@Listeners(TestListener.class)
public abstract class BaseWebTest {

    @BeforeMethod(alwaysRun = true)
    public void setUpWeb() {
        WebDriver driver = WebDriverFactory.createDriver();
        DriverManager.setDriver(driver);
        driver.get(ConfigManager.get("base.url"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDownWeb() {
        DriverManager.quitDriver();
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }
}
