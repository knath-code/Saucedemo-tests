package com.saucedemo.hooks;

import com.saucedemo.utils.DriverManager;
import com.saucedemo.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber lifecycle hooks.
 * <ul>
 *   <li>@Before – ensures a fresh driver is ready for each scenario.</li>
 *   <li>@After  – captures screenshot + HTML dump on failure, then quits driver.</li>
 * </ul>
 */
public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 0)
    public void setUp(Scenario scenario) {
        log.info("▶ Starting scenario: {}", scenario.getName());
        // Initialise driver (no-op if already alive on this thread)
        DriverManager.getDriver();
    }

    @After(order = 0)
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();

        if (scenario.isFailed()) {
            log.error("✗ Scenario FAILED: {}", scenario.getName());

            // Capture visual evidence
            String screenshotPath = ScreenshotUtil.captureScreenshot(
                    driver, scenario.getName());
            String htmlPath = ScreenshotUtil.captureHtmlDump(
                    driver, scenario.getName());

            // Attach screenshot bytes to the Cucumber report
            try {
                byte[] bytes = java.nio.file.Files.readAllBytes(
                        java.nio.file.Paths.get(screenshotPath));
                scenario.attach(bytes, "image/png", "Failure screenshot");
            } catch (Exception e) {
                log.warn("Could not attach screenshot to report: {}", e.getMessage());
            }

            log.error("  Screenshot : {}", screenshotPath);
            log.error("  HTML dump  : {}", htmlPath);
        } else {
            log.info("✓ Scenario PASSED: {}", scenario.getName());
        }

        DriverManager.quitDriver();
    }
}
