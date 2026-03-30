@inventory @cart
Feature: Inventory and Cart Management
  As a logged-in customer, I want to browse products and manage my cart
  so that I can proceed to checkout.

  Background:
    Given I am logged in as a standard user

  @smoke
  Scenario: Verify product listing
    Then the inventory page should display list of products

  @smoke @happy-path
  Scenario: Add product to cart
    When I add a product to the cart
    Then the cart count should increase

  @regression
  Scenario: Remove product from cart
    Given a product is added to the cart
    When I remove the product from the inventory page
    Then the cart should be empty

  @regression
  Scenario: Verify cart persistence on refresh
    Given I have items in the cart
    When I refresh the page
    Then the cart items should persist
