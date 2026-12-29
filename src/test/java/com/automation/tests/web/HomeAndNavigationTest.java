package com.automation.tests.web;

import com.automation.framework.pages.HomePage;
import com.automation.framework.pages.LoginPage;
import com.automation.framework.pages.ProductsPage;
import com.automation.tests.base.BaseWebTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Web UI Automation")
@Feature("Home & Navigation")
public class HomeAndNavigationTest extends BaseWebTest {

    @Test(groups = {"smoke", "web"}, description = "Verify home page loads and primary navigation works")
    @Description("Validates the home page logo, title, and navigation to Products and Login pages")
    public void verifyHomeNavigationFlows() {
        HomePage homePage = new HomePage(driver());
        assertThat(homePage.isLoaded()).isTrue();
        assertThat(homePage.getPageTitle()).contains("Automation Exercise");

        ProductsPage productsPage = homePage.goToProducts();
        assertThat(productsPage.getSectionTitle()).containsIgnoringCase("ALL PRODUCTS");

        LoginPage loginPage = new HomePage(driver()).goToLogin();
        assertThat(loginPage.isLoaded()).isTrue();
    }
}
