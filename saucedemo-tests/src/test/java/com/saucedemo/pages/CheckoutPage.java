package com.saucedemo.pages;

import com.saucedemo.utils.TestConfig;
import com.saucedemo.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object covering both checkout-step-one and checkout-step-two,
 * plus the order-complete confirmation screen.
 */
public class CheckoutPage extends BasePage {

    // ── Step 1 locators ───────────────────────────────────────────────────────
    private static final By FIRST_NAME_INPUT  = By.id("first-name");
    private static final By LAST_NAME_INPUT   = By.id("last-name");
    private static final By ZIP_INPUT         = By.id("postal-code");
    private static final By CONTINUE_BUTTON   = By.id("continue");

    // ── Step 2 locators ───────────────────────────────────────────────────────
    private static final By FINISH_BUTTON     = By.id("finish");
    private static final By SUMMARY_CONTAINER = By.id("checkout_summary_container");

    // ── Confirmation locators ─────────────────────────────────────────────────
    private static final By COMPLETE_HEADER   = By.cssSelector(".complete-header");
    private static final By COMPLETE_CONTAINER = By.id("checkout_complete_container");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    /** Fill step-1 and advance to the order summary. */
    public CheckoutPage fillShippingInfo(String firstName, String lastName, String zip) {
        WaitHelper.waitForUrlContains(driver, TestConfig.CHECKOUT_STEP1_FRAGMENT);
        type(FIRST_NAME_INPUT, firstName);
        type(LAST_NAME_INPUT,  lastName);
        type(ZIP_INPUT,        zip);
        click(CONTINUE_BUTTON);
        return this;
    }

    /** Click Finish on step-2 summary. */
    public CheckoutPage placeOrder() {
        WaitHelper.waitForUrlContains(driver, TestConfig.CHECKOUT_STEP2_FRAGMENT);
        WaitHelper.waitForVisible(driver, SUMMARY_CONTAINER);
        click(FINISH_BUTTON);
        return this;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    public boolean isOrderComplete() {
        try {
            WaitHelper.waitForUrlContains(driver, TestConfig.CHECKOUT_COMPLETE_FRAGMENT);
            return isDisplayed(COMPLETE_CONTAINER);
        } catch (Exception e) {
            return false;
        }
    }

    public String getCompleteHeaderText() {
        return getText(COMPLETE_HEADER);
    }
}
