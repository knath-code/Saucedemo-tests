package com.saucedemo.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Centralised explicit-wait helpers.
 * All timeouts are driven from {@code DEFAULT_TIMEOUT_SEC} – no Thread.sleep allowed.
 */
public final class WaitHelper {

    public static final int DEFAULT_TIMEOUT_SEC = 10;
    public static final int SHORT_TIMEOUT_SEC   = 5;

    private WaitHelper() {}

    // ── element waits ────────────────────────────────────────────────────────

    public static WebElement waitForVisible(WebDriver driver, By locator) {
        return waitForVisible(driver, locator, DEFAULT_TIMEOUT_SEC);
    }

    public static WebElement waitForVisible(WebDriver driver, By locator, int seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SEC))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void waitForInvisibility(WebDriver driver, By locator) {
        new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SEC))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // ── URL / title waits ─────────────────────────────────────────────────────

    public static void waitForUrlContains(WebDriver driver, String fragment) {
        new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SEC))
                .until(ExpectedConditions.urlContains(fragment));
    }

    public static void waitForTitleContains(WebDriver driver, String title) {
        new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT_SEC))
                .until(ExpectedConditions.titleContains(title));
    }

    // ── text presence ─────────────────────────────────────────────────────────

    public static boolean isTextPresent(WebDriver driver, By locator, String text) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(SHORT_TIMEOUT_SEC))
                    .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
