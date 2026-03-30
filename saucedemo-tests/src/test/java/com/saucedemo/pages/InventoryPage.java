package com.saucedemo.pages;

import com.saucedemo.utils.TestConfig;
import com.saucedemo.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for {@code /inventory.html} – the main product listing.
 */
public class InventoryPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private static final By INVENTORY_CONTAINER  = By.id("inventory_container");
    private static final By INVENTORY_ITEMS      = By.cssSelector(".inventory_item");
    private static final By CART_BADGE           = By.cssSelector(".shopping_cart_badge");
    private static final By CART_ICON            = By.cssSelector(".shopping_cart_link");
    private static final By SORT_DROPDOWN        = By.cssSelector("[data-test='product-sort-container']");
    private static final By BURGER_MENU          = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK          = By.id("logout_sidebar_link");

    /**
     * Data-test attribute pattern for "Add to cart" buttons.
     * e.g.  data-test="add-to-cart-sauce-labs-backpack"
     */
    private static final String ADD_BTN_ATTR     = "[data-test^='add-to-cart']";
    private static final String REMOVE_BTN_ATTR  = "[data-test^='remove']";

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    /** Waits until the inventory page is fully loaded. */
    public InventoryPage waitUntilLoaded() {
        WaitHelper.waitForUrlContains(driver, TestConfig.INVENTORY_URL_FRAGMENT);
        WaitHelper.waitForVisible(driver, INVENTORY_CONTAINER);
        return this;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    public boolean isLoaded() {
        return isDisplayed(INVENTORY_CONTAINER);
    }

    public int getProductCount() {
        List<WebElement> items = driver.findElements(INVENTORY_ITEMS);
        return items.size();
    }

    public int getCartCount() {
        try {
            WebElement badge = WaitHelper.waitForVisible(driver, CART_BADGE,
                    WaitHelper.SHORT_TIMEOUT_SEC);
            return Integer.parseInt(badge.getText().trim());
        } catch (Exception e) {
            return 0;   // badge absent → cart empty
        }
    }

    public boolean isCartBadgeVisible() {
        return isDisplayed(CART_BADGE);
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    /** Adds the first available product to the cart. */
    public InventoryPage addFirstProductToCart() {
        List<WebElement> addButtons = driver.findElements(By.cssSelector(ADD_BTN_ATTR));
        if (addButtons.isEmpty()) {
            throw new IllegalStateException("No 'Add to cart' buttons found on inventory page");
        }
        addButtons.get(0).click();
        return this;
    }

    /** Adds the product at the specified 0-based index. */
    public InventoryPage addProductToCartAtIndex(int index) {
        List<WebElement> addButtons = driver.findElements(By.cssSelector(ADD_BTN_ATTR));
        if (index >= addButtons.size()) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " out of bounds for " + addButtons.size() + " products");
        }
        addButtons.get(index).click();
        return this;
    }

    /** Removes the first product that shows a "Remove" button. */
    public InventoryPage removeFirstProductFromCart() {
        List<WebElement> removeButtons = driver.findElements(By.cssSelector(REMOVE_BTN_ATTR));
        if (removeButtons.isEmpty()) {
            throw new IllegalStateException("No 'Remove' buttons found – cart may be empty");
        }
        removeButtons.get(0).click();
        return this;
    }

    public CartPage clickCartIcon() {
        click(CART_ICON);
        return new CartPage(driver);
    }

    public InventoryPage refresh() {
        driver.navigate().refresh();
        waitUntilLoaded();
        return this;
    }

    public LoginPage logout() {
        click(BURGER_MENU);
        WaitHelper.waitForVisible(driver, LOGOUT_LINK);
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}
