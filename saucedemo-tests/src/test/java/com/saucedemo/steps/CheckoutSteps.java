package com.saucedemo.steps;

import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.utils.DriverManager;
import io.cucumber.java.en.*;
import org.assertj.core.api.Assertions;
import org.openqa.selenium.WebDriver;

/**
 * Step definitions for checkout and order confirmation steps.
 */
public class CheckoutSteps {

    private final WebDriver driver = DriverManager.getDriver();
    private CheckoutPage checkoutPage;

    @When("I fill in my shipping information")
    public void iFillInMyShippingInformation() {
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillShippingInfo("John", "Doe", "12345");
    }

    @When("I place the order")
    public void iPlaceTheOrder() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(driver);
        }
        checkoutPage.placeOrder();
    }

    @Then("the order should be confirmed")
    public void theOrderShouldBeConfirmed() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(driver);
        }
        Assertions.assertThat(checkoutPage.isOrderComplete())
                .as("Order confirmation page should be displayed")
                .isTrue();

        String headerText = checkoutPage.getCompleteHeaderText();
        Assertions.assertThat(headerText)
                .as("Confirmation header should say 'Thank you'")
                .containsIgnoringCase("Thank you");
    }
}
