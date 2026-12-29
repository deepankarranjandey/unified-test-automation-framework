package com.automation.framework.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for shopping cart verification and item management.
 */
public class CartPage extends BasePage {

    private static final By CART_ITEMS = By.cssSelector("#cart_info_table tbody tr");
    private static final By CART_ITEM_NAMES = By.cssSelector("#cart_info_table td.cart_description h4 a");
    private static final By DELETE_FIRST_ITEM = By.cssSelector("#cart_info_table a.cart_quantity_delete");
    private static final By EMPTY_CART_MESSAGE = By.id("empty_cart");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Get number of items in cart")
    public int getCartItemCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    @Step("Get product names in cart")
    public List<String> getCartItemNames() {
        List<WebElement> items = driver.findElements(CART_ITEM_NAMES);
        return items.stream().map(el -> el.getText().trim()).toList();
    }

    @Step("Remove first item from cart")
    public CartPage removeFirstItem() {
        jsClick(DELETE_FIRST_ITEM);
        return this;
    }

    @Step("Verify empty cart message is displayed")
    public boolean isCartEmpty() {
        return isDisplayed(EMPTY_CART_MESSAGE);
    }
}
