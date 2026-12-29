package com.automation.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for product listing, search, and add-to-cart flows.
 */
public class ProductsPage extends BasePage {

    private static final By ALL_PRODUCTS_TITLE = By.cssSelector(".features_items h2.title");
    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");
    private static final By PRODUCT_CARDS = By.cssSelector(".features_items .productinfo p");
    private static final By FIRST_ADD_TO_CART = By.cssSelector(".features_items .productinfo a.add-to-cart");
    private static final By VIEW_CART_MODAL_LINK = By.cssSelector("#cartModal a[href='/view_cart']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify Products page title is displayed")
    public String getSectionTitle() {
        return getText(ALL_PRODUCTS_TITLE);
    }

    @Step("Search for product: {query}")
    public ProductsPage searchProduct(String query) {
        type(SEARCH_INPUT, query);
        jsClick(SEARCH_BUTTON);
        return this;
    }

    @Step("Get displayed product names")
    public List<String> getDisplayedProductNames() {
        findVisible(PRODUCT_CARDS);
        List<WebElement> elements = driver.findElements(PRODUCT_CARDS);
        return elements.stream()
                .map(el -> el.getText().trim())
                .toList();
    }

    @Step("Add first displayed product to cart and open cart")
    public CartPage addFirstProductToCartAndViewCart() {
        jsClick(FIRST_ADD_TO_CART);
        jsClick(VIEW_CART_MODAL_LINK);
        return new CartPage(driver);
    }
}
