package com.saucedemo.steps;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.DriverManager;
import com.saucedemo.utils.TestConfig;
import io.cucumber.java.en.*;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for {@code inventory_cart.feature} and shared cart steps
 * referenced from the smoke feature.
 */
public class InventoryCartSteps {

    private final WebDriver driver = DriverManager.getDriver();
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    // ── Given ─────────────────────────────────────────────────────────────────

    @Given("I am logged in as a standard user")
    public void iAmLoggedInAsStandardUser() {
        LoginPage login = new LoginPage(driver);
        login.open()
             .loginWith(TestConfig.STANDARD_USER, TestConfig.VALID_PASSWORD);

        inventoryPage = new InventoryPage(driver);
        inventoryPage.waitUntilLoaded();
    }

    @Given("a product is added to the cart")
    public void aProductIsAddedToTheCart() {
        inventoryPage = resolveInventoryPage();
        inventoryPage.addFirstProductToCart();
        Assertions.assertThat(inventoryPage.getCartCount())
                .as("Cart should have at least one item after adding")
                .isGreaterThan(0);
    }

    @Given("I have items in the cart")
    public void iHaveItemsInTheCart() {
        // Reuse the add-product step
        aProductIsAddedToTheCart();
    }

    // ── When ──────────────────────────────────────────────────────────────────

    @When("I add a product to the cart")
    public void iAddAProductToTheCart() {
        inventoryPage = resolveInventoryPage();
        inventoryPage.addFirstProductToCart();
    }

    @When("I remove the product from the inventory page")
    public void iRemoveTheProductFromInventoryPage() {
        inventoryPage = resolveInventoryPage();
        inventoryPage.removeFirstProductFromCart();
    }

    @When("I refresh the page")
    public void iRefreshThePage() {
        inventoryPage = resolveInventoryPage();
        inventoryPage.refresh();
    }

    @When("I navigate to the cart")
    public void iNavigateToTheCart() {
        inventoryPage = resolveInventoryPage();
        cartPage = inventoryPage.clickCartIcon();
        cartPage.waitUntilLoaded();
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        if (cartPage == null) {
            throw new IllegalStateException("CartPage is null – did you navigate to the cart first?");
        }
        cartPage.clickCheckout();
    }

    // ── Then ──────────────────────────────────────────────────────────────────

    @Then("the inventory page should display list of products")
    public void inventoryPageShouldDisplayProducts() {
        inventoryPage = resolveInventoryPage();
        int count = inventoryPage.getProductCount();
        Assertions.assertThat(count)
                .as("Inventory should display at least one product")
                .isGreaterThan(0);
    }

    @Then("the cart count should increase")
    public void cartCountShouldIncrease() {
        inventoryPage = resolveInventoryPage();
        Assertions.assertThat(inventoryPage.getCartCount())
                .as("Cart badge count should be > 0 after adding a product")
                .isGreaterThan(0);
    }

    @Then("the cart should be empty")
    public void cartShouldBeEmpty() {
        inventoryPage = resolveInventoryPage();
        Assertions.assertThat(inventoryPage.isCartBadgeVisible())
                .as("Cart badge should not be visible when cart is empty")
                .isFalse();
    }

    @Then("the cart items should persist")
    public void cartItemsShouldPersist() {
        inventoryPage = resolveInventoryPage();
        Assertions.assertThat(inventoryPage.getCartCount())
                .as("Cart items should still be present after page refresh")
                .isGreaterThan(0);
    }

    @Then("the cart should contain items")
    public void cartShouldContainItems() {
        if (cartPage == null) {
            throw new IllegalStateException("CartPage is null – navigate to cart first");
        }
        Assertions.assertThat(cartPage.getCartItemCount())
                .as("Cart should contain at least one item")
                .isGreaterThan(0);
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    /**
     * Lazily resolve InventoryPage – some steps may be called without the
     * Background having set it (e.g. smoke feature uses LoginSteps for login).
     */
    private InventoryPage resolveInventoryPage() {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage(driver);
            inventoryPage.waitUntilLoaded();
        }
        return inventoryPage;
    }
}
