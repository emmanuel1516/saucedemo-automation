Feature: SauceDemo smoke tests

  Scenario: Access the SauceDemo website
    Given the user opens the SauceDemo website
    Then the page title should be "Swag Labs"

  Scenario: Successful login
    Given the user opens the SauceDemo website
    When the user logs in with "standard_user" and "secret_sauce"
    Then the inventory page should be displayed

  Scenario: Add a product to the cart
    Given the user opens the SauceDemo website
    When the user logs in with "standard_user" and "secret_sauce"
    And the user adds "Sauce Labs Backpack" to the cart
    Then the cart should contain 1 product
