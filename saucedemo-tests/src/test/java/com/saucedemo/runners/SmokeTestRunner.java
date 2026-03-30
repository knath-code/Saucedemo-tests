package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for the end-to-end smoke scenario.
 * Runs all scenarios tagged @smoke and @e2e.
 */
@CucumberOptions(
        features  = "src/test/resources/features/smoke.feature",
        glue      = {"com.saucedemo.steps", "com.saucedemo.hooks"},
        tags      = "@smoke and @e2e",
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/smoke/report.html",
                "json:target/cucumber-reports/smoke/report.json",
                "junit:target/cucumber-reports/smoke/report.xml"
        },
        monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
}
