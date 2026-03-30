package com.saucedemo.pages;

import com.saucedemo.utils.WaitHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/**
 * Abstract base page – every Page Object extends this.
 * Provides a consistent, explicit-wait-based interaction API.
 */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ── protected helpers ────────────────────────────────────────────────────

    protected WebElement waitAndFind(By locator) {
        return WaitHelper.waitForVisible(driver, locator);
    }

    protected void click(By locator) {
        WaitHelper.waitForClickable(driver, locator).click();
    }

    protected void type(By locator, String text) {
        WebElement el = WaitHelper.waitForVisible(driver, locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return WaitHelper.waitForVisible(driver, locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return WaitHelper.waitForVisible(driver, locator,
                    WaitHelper.SHORT_TIMEOUT_SEC).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void scrollIntoView(By locator) {
        WebElement el = waitAndFind(locator);
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", el);
    }

    protected String currentUrl() {
        return driver.getCurrentUrl();
    }
}
