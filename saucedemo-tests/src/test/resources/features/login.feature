@login
Feature: Login Functionality
  As a customer, I want to log in to SauceDemo so that I can browse and purchase products.

  Background:
    Given I am on the login page

  @smoke @happy-path
  Scenario: Successful login with valid credentials
    When I enter valid username and password
    And I click the login button
    Then I should be redirected to the inventory page

  @negative
  Scenario: Login with invalid credentials
    When I enter invalid username and password
    And I click the login button
    Then I should see an error message
    And the error message should indicate invalid credentials

  @negative
  Scenario: Login with empty fields
    When I click the login button without entering credentials
    Then I should see validation errors
    And the error message should indicate username is required

  @negative
  Scenario: Locked user login attempt
    When I login with a locked user account
    Then I should see a locked user error message
