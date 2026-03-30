package com.saucedemo.steps;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.DriverManager;
import com.saucedemo.utils.TestConfig;
import io.cucumber.java.en.*;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for {@code login.feature} and shared login steps
 * referenced from other features.
 */
public class LoginSteps {

    private final WebDriver driver = DriverManager.getDriver();
    private final LoginPage loginPage = new LoginPage(driver);

    // ── Given ─────────────────────────────────────────────────────────────────

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.open();
        Assertions.assertThat(loginPage.isOnLoginPage())
                .as("Login page should be visible")
                .isTrue();
    }

    // ── When ──────────────────────────────────────────────────────────────────

    @When("I enter valid username and password")
    public void iEnterValidUsernameAndPassword() {
        loginPage.enterUsername(TestConfig.STANDARD_USER)
                 .enterPassword(TestConfig.VALID_PASSWORD);
    }

    @When("I enter invalid username and password")
    public void iEnterInvalidUsernameAndPassword() {
        loginPage.enterUsername(TestConfig.INVALID_USER)
                 .enterPassword(TestConfig.WRONG_PASSWORD);
    }

    @When("I click the login button")
    public void iClickTheLoginButton() {
        loginPage.clickLogin();
    }

    @When("I click the login button without entering credentials")
    public void iClickLoginWithoutCredentials() {
        // Leave username and password empty
        loginPage.clickLogin();
    }

    @When("I login with a locked user account")
    public void iLoginWithLockedUser() {
        loginPage.loginWith(TestConfig.LOCKED_USER, TestConfig.VALID_PASSWORD);
    }

    // ── Then ──────────────────────────────────────────────────────────────────

    @Then("I should be redirected to the inventory page")
    public void iShouldBeRedirectedToInventoryPage() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.waitUntilLoaded();

        Assertions.assertThat(driver.getCurrentUrl())
                .as("URL should contain /inventory.html")
                .contains(TestConfig.INVENTORY_URL_FRAGMENT);

        Assertions.assertThat(inventoryPage.isLoaded())
                .as("Inventory page should be loaded")
                .isTrue();
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        Assertions.assertThat(loginPage.isErrorDisplayed())
                .as("Error message should be displayed")
                .isTrue();
    }

    @Then("the error message should indicate invalid credentials")
    public void errorMessageShouldIndicateInvalidCredentials() {
        Assertions.assertThat(loginPage.getErrorMessage())
                .as("Error text should match invalid-credentials message")
                .isEqualTo(TestConfig.ERR_INVALID_CREDS);
    }

    @Then("I should see validation errors")
    public void iShouldSeeValidationErrors() {
        Assertions.assertThat(loginPage.isErrorDisplayed())
                .as("Validation error message should be displayed")
                .isTrue();
    }

    @Then("the error message should indicate username is required")
    public void errorMessageShouldIndicateUsernameRequired() {
        Assertions.assertThat(loginPage.getErrorMessage())
                .as("Error should say username is required")
                .isEqualTo(TestConfig.ERR_REQUIRED_USERNAME);
    }

    @Then("I should see a locked user error message")
    public void iShouldSeeLockedUserErrorMessage() {
        Assertions.assertThat(loginPage.isErrorDisplayed())
                .as("Error message should be displayed for locked user")
                .isTrue();

        Assertions.assertThat(loginPage.getErrorMessage())
                .as("Error text should match locked-user message")
                .isEqualTo(TestConfig.ERR_LOCKED_USER);
    }
}
