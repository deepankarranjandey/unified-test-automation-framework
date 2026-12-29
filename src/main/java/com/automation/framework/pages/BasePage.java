package com.automation.framework.pages;

import com.automation.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Base Page Object providing explicit wait wrappers and resilient interaction helpers
 * shared across desktop web and mobile web tests.
 */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected WebElement findVisible(By locator) {
        return WaitUtils.waitForVisible(driver, locator);
    }

    protected void click(By locator) {
        WebElement element = WaitUtils.waitForClickable(driver, locator);
        scrollToElement(element);
        element.click();
    }

    protected void jsClick(By locator) {
        WebElement element = WaitUtils.waitForVisible(driver, locator);
        scrollToElement(element);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void type(By locator, String text) {
        WebElement element = findVisible(locator);
        scrollToElement(element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return findVisible(locator).getText().trim();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return findVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
