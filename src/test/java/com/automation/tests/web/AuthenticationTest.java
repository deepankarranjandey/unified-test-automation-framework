package com.automation.tests.web;

import com.automation.framework.pages.HomePage;
import com.automation.framework.pages.LoginPage;
import com.automation.framework.utils.TestDataFactory;
import com.automation.tests.base.BaseWebTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Web UI Automation")
@Feature("Authentication")
public class AuthenticationTest extends BaseWebTest {

    @Test(groups = {"smoke", "web"}, description = "Verify error message on invalid login credentials")
    @Description("Attempts login with an unregistered email and verifies the validation message")
    public void verifyInvalidLoginShowsError() {
        LoginPage loginPage = new HomePage(driver())
                .goToLogin()
                .loginExpectingFailure(TestDataFactory.uniqueEmail(), "InvalidPass123!");

        assertThat(loginPage.getLoginErrorMessage())
                .containsIgnoringCase("Your email or password is incorrect!");
    }
}
