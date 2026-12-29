package com.automation.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for user login and signup forms.
 */
public class LoginPage extends BasePage {

    private static final By LOGIN_HEADER = By.cssSelector(".login-form h2");
    private static final By LOGIN_EMAIL = By.cssSelector("input[data-qa='login-email']");
    private static final By LOGIN_PASSWORD = By.cssSelector("input[data-qa='login-password']");
    private static final By LOGIN_BUTTON = By.cssSelector("button[data-qa='login-button']");
    private static final By LOGIN_ERROR_MSG = By.cssSelector(".login-form p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify Login page is loaded")
    public boolean isLoaded() {
        return isDisplayed(LOGIN_HEADER);
    }

    @Step("Attempt login with email: {email}")
    public LoginPage loginExpectingFailure(String email, String password) {
        type(LOGIN_EMAIL, email);
        type(LOGIN_PASSWORD, password);
        click(LOGIN_BUTTON);
        return this;
    }

    @Step("Get login error message")
    public String getLoginErrorMessage() {
        return getText(LOGIN_ERROR_MSG);
    }
}
