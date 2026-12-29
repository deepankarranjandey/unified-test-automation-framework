package com.automation.tests.web;

import com.automation.framework.pages.CartPage;
import com.automation.framework.pages.HomePage;
import com.automation.framework.pages.ProductsPage;
import com.automation.tests.base.BaseWebTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.annotations.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@Epic("Web UI Automation")
@Feature("Product Search & Cart")
public class ProductSearchAndCartTest extends BaseWebTest {

    @Test(groups = {"regression", "web"}, description = "Search for a product, add to cart, and verify cart contents")
    @Description("End-to-end e-commerce flow: search 'Tshirt', add first match to cart, verify item, then remove it")
    public void verifySearchAddToCartAndRemove() {
        ProductsPage productsPage = new HomePage(driver())
                .goToProducts()
                .searchProduct("Tshirt");

        assertThat(productsPage.getSectionTitle()).containsIgnoringCase("SEARCHED PRODUCTS");

        List<String> productNames = productsPage.getDisplayedProductNames();
        assertThat(productNames).isNotEmpty();

        CartPage cartPage = productsPage.addFirstProductToCartAndViewCart();
        assertThat(cartPage.getCartItemCount()).isGreaterThanOrEqualTo(1);

        cartPage.removeFirstItem();
        assertThat(cartPage.isCartEmpty()).isTrue();
    }
}
