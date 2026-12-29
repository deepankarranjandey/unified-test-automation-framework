package com.automation.tests.mobile;

import com.automation.framework.pages.CartPage;
import com.automation.framework.pages.HomePage;
import com.automation.framework.pages.ProductsPage;
import com.automation.tests.base.BaseMobileTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Mobile Web Automation (Appium)")
@Feature("Mobile E-Commerce Flow")
public class MobileStoreTest extends BaseMobileTest {

    @Test(groups = {"mobile", "regression"}, description = "Verify mobile web home page, search, and add-to-cart via Appium")
    @Description("Runs on Android Chrome / iOS Safari via AppiumDriver, reusing shared Page Objects")
    public void verifyMobileSearchAndCartFlow() {
        HomePage homePage = new HomePage(appiumDriver());
        assertThat(homePage.isLoaded()).isTrue();

        ProductsPage productsPage = homePage
                .goToProducts()
                .searchProduct("Dress");

        assertThat(productsPage.getDisplayedProductNames()).isNotEmpty();

        CartPage cartPage = productsPage.addFirstProductToCartAndViewCart();
        assertThat(cartPage.getCartItemCount()).isGreaterThanOrEqualTo(1);
    }
}
