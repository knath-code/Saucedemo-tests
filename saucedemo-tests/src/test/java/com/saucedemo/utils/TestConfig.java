package com.saucedemo.utils;

/**
 * Central configuration constants – override via system properties where needed.
 */
public final class TestConfig {

    private TestConfig() {}

    public static final String BASE_URL =
            System.getProperty("baseUrl", "https://www.saucedemo.com");

    // ── SauceDemo credentials ─────────────────────────────────────────────────
    public static final String STANDARD_USER  = "standard_user";
    public static final String LOCKED_USER    = "locked_out_user";
    public static final String INVALID_USER   = "invalid_user";
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String WRONG_PASSWORD = "wrong_password";

    // ── Expected messages ─────────────────────────────────────────────────────
    public static final String ERR_INVALID_CREDS =
            "Epic sadface: Username and password do not match any user in this service";
    public static final String ERR_LOCKED_USER =
            "Epic sadface: Sorry, this user has been locked out.";
    public static final String ERR_REQUIRED_USERNAME =
            "Epic sadface: Username is required";
    public static final String ERR_REQUIRED_PASSWORD =
            "Epic sadface: Password is required";

    // ── URLs ──────────────────────────────────────────────────────────────────
    public static final String INVENTORY_URL_FRAGMENT = "/inventory.html";
    public static final String CART_URL_FRAGMENT      = "/cart.html";
    public static final String CHECKOUT_STEP1_FRAGMENT = "/checkout-step-one.html";
    public static final String CHECKOUT_STEP2_FRAGMENT = "/checkout-step-two.html";
    public static final String CHECKOUT_COMPLETE_FRAGMENT = "/checkout-complete.html";
}
