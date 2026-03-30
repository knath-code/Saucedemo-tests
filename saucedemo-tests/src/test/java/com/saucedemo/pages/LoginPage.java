package com.saucedemo.pages;

import com.saucedemo.utils.TestConfig;
import com.saucedemo.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for {@code https://www.saucedemo.com} (login screen).
 *
 * Locator strategy: data-test attributes are preferred – they are
 * purpose-built for automation and survive CSS refactors.
 */
public class LoginPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────────────────
    private static final By USERNAME_INPUT  = By.id("user-name");
    private static final By PASSWORD_INPUT  = By.id("password");
    private static final By LOGIN_BUTTON    = By.id("login-button");
    private static final By ERROR_MESSAGE   = By.cssSelector("[data-test='error']");
    private static final By ERROR_ICON      = By.cssSelector(".error-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // ── Navigation ────────────────────────────────────────────────────────────

    public LoginPage open() {
        driver.get(TestConfig.BASE_URL);
        WaitHelper.waitForVisible(driver, LOGIN_BUTTON);
        return this;
    }

    // ── Actions ───────────────────────────────────────────────────────────────

    public LoginPage enterUsername(String username) {
        type(USERNAME_INPUT, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_INPUT, password);
        return this;
    }

    public LoginPage clickLogin() {
        click(LOGIN_BUTTON);
        return this;
    }

    /**
     * Convenience: fill credentials and submit in one call.
     */
    public LoginPage loginWith(String username, String password) {
        return enterUsername(username)
                .enterPassword(password)
                .clickLogin();
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    public boolean isErrorDisplayed() {
        return isDisplayed(ERROR_MESSAGE);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public boolean isOnLoginPage() {
        return isDisplayed(LOGIN_BUTTON);
    }
}
