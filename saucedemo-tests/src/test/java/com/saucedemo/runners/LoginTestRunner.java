package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for Feature 8 – Login Functionality.
 * Tags filter to @login scenarios only.
 */
@CucumberOptions(
        features  = "src/test/resources/features/login.feature",
        glue      = {"com.saucedemo.steps", "com.saucedemo.hooks"},
        tags      = "@login",
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/login/report.html",
                "json:target/cucumber-reports/login/report.json",
                "junit:target/cucumber-reports/login/report.xml"
        },
        monochrome = true
)
public class LoginTestRunner extends AbstractTestNGCucumberTests {
}
