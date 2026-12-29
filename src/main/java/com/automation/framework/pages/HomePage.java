package com.automation.framework.pages;

import com.automation.framework.config.ConfigManager;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the AutomationExercise home page (desktop and mobile web).
 */
public class HomePage extends BasePage {

    private static final By LOGO = By.cssSelector("div.logo img");
    private static final By PRODUCTS_LINK = By.cssSelector("a[href='/products']");
    private static final By LOGIN_LINK = By.cssSelector("a[href='/login']");
    private static final By CART_LINK = By.cssSelector("a[href='/view_cart']");
    private static final By FEATURED_ITEMS_HEADER = By.cssSelector(".features_items h2.title");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify home page logo and featured items are visible")
    public boolean isLoaded() {
        return isDisplayed(LOGO) && isDisplayed(FEATURED_ITEMS_HEADER);
    }

    @Step("Navigate to Products page")
    public ProductsPage goToProducts() {
        jsClick(PRODUCTS_LINK);
        if (!driver.getCurrentUrl().contains("/products")) {
            driver.get(ConfigManager.get("base.url") + "/products");
        }
        return new ProductsPage(driver);
    }

    @Step("Navigate to Signup / Login page")
    public LoginPage goToLogin() {
        jsClick(LOGIN_LINK);
        if (!driver.getCurrentUrl().contains("/login")) {
            driver.get(ConfigManager.get("base.url") + "/login");
        }
        return new LoginPage(driver);
    }

    @Step("Navigate to Cart page")
    public CartPage goToCart() {
        jsClick(CART_LINK);
        if (!driver.getCurrentUrl().contains("/view_cart")) {
            driver.get(ConfigManager.get("base.url") + "/view_cart");
        }
        return new CartPage(driver);
    }
}
