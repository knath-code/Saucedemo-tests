package com.saucedemo.pages;

import com.saucedemo.utils.TestConfig;
import com.saucedemo.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for {@code /cart.html}.
 */
public class CartPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private static final By CART_CONTAINER   = By.id("cart_contents_container");
    private static final By CART_ITEMS       = By.cssSelector(".cart_item");
    private static final By REMOVE_BUTTONS   = By.cssSelector("[data-test^='remove']");
    private static final By CHECKOUT_BUTTON  = By.id("checkout");
    private static final By CONTINUE_BUTTON  = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    public CartPage waitUntilLoaded() {
        WaitHelper.waitForUrlContains(driver, TestConfig.CART_URL_FRAGMENT);
        WaitHelper.waitForVisible(driver, CART_CONTAINER);
        return this;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    public int getCartItemCount() {
        return driver.findElements(CART_ITEMS).size();
    }

    public boolean isCartEmpty() {
        return getCartItemCount() == 0;
    }

    public boolean isLoaded() {
        return isDisplayed(CART_CONTAINER);
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    public CartPage removeFirstItem() {
        List<WebElement> removes = driver.findElements(REMOVE_BUTTONS);
        if (removes.isEmpty()) {
            throw new IllegalStateException("Cart is already empty");
        }
        removes.get(0).click();
        return this;
    }

    public CheckoutPage clickCheckout() {
        click(CHECKOUT_BUTTON);
        return new CheckoutPage(driver);
    }

    public InventoryPage continueShopping() {
        click(CONTINUE_BUTTON);
        return new InventoryPage(driver);
    }
}
