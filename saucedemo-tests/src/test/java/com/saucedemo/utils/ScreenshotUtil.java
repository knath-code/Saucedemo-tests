package com.saucedemo.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures a screenshot (PNG) and an HTML source dump on scenario failure.
 * Files land under {@code screenshots/} in the working directory.
 */
public final class ScreenshotUtil {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "screenshots";
    private static final DateTimeFormatter TS_FMT =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotUtil() {}

    /**
     * Saves a PNG screenshot.
     *
     * @param driver   active WebDriver
     * @param scenario descriptive label (used in filename)
     * @return absolute path of the saved file, or empty string on error
     */
    public static String captureScreenshot(WebDriver driver, String scenario) {
        ensureDir();
        String filename = sanitise(scenario) + "_" + timestamp() + ".png";
        Path dest = Paths.get(SCREENSHOT_DIR, filename);

        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            log.error("Screenshot saved → {}", dest.toAbsolutePath());
            return dest.toAbsolutePath().toString();
        } catch (IOException e) {
            log.error("Could not save screenshot: {}", e.getMessage());
            return "";
        }
    }

    /**
     * Saves the current page's HTML source to disk.
     *
     * @param driver   active WebDriver
     * @param scenario descriptive label (used in filename)
     * @return absolute path of the saved file, or empty string on error
     */
    public static String captureHtmlDump(WebDriver driver, String scenario) {
        ensureDir();
        String filename = sanitise(scenario) + "_" + timestamp() + ".html";
        Path dest = Paths.get(SCREENSHOT_DIR, filename);

        try {
            String html = driver.getPageSource();
            Files.writeString(dest, html);
            log.error("HTML dump saved → {}", dest.toAbsolutePath());
            return dest.toAbsolutePath().toString();
        } catch (IOException e) {
            log.error("Could not save HTML dump: {}", e.getMessage());
            return "";
        }
    }

    // ── helpers ───────────────────────────────────────────────────────────────

    private static void ensureDir() {
        File dir = new File(SCREENSHOT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    private static String timestamp() {
        return LocalDateTime.now().format(TS_FMT);
    }

    private static String sanitise(String name) {
        return name.replaceAll("[^a-zA-Z0-9_\\-]", "_").toLowerCase();
    }
}
