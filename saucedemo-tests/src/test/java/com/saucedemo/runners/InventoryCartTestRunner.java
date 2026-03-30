package com.saucedemo.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestNG runner for Feature 9 – Inventory and Cart Management.
 */
@CucumberOptions(
        features  = "src/test/resources/features/inventory_cart.feature",
        glue      = {"com.saucedemo.steps", "com.saucedemo.hooks"},
        tags      = "@inventory or @cart",
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/inventory-cart/report.html",
                "json:target/cucumber-reports/inventory-cart/report.json",
                "junit:target/cucumber-reports/inventory-cart/report.xml"
        },
        monochrome = true
)
public class InventoryCartTestRunner extends AbstractTestNGCucumberTests {
}
