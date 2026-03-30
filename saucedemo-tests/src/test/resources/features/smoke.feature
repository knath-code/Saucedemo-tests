@smoke1 @e2ee
Feature: End-to-End Happy Path Smoke
  A single, linear smoke that validates the full purchasing journey:
  login → browse → add to cart → checkout → order confirmation.

  Scenario: Complete purchase journey from login to order confirmation
    Given I am on the login page
    When I enter valid username and password
    And I click the login button
    Then I should be redirected to the inventory page

    When I add a product to the cart
    Then the cart count should increase

    When I navigate to the cart
    Then the cart should contain items

    When I proceed to checkout
    And I fill in my shipping information
    And I place the order
    Then the order should be confirmed
