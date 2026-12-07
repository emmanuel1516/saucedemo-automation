Feature: SauceDemo checkout

  Scenario: Access the SauceDemo website
    Given the user opens the SauceDemo website
    Then the page title should be "Swag Labs"

  Scenario: Successful login
    Given the user opens the SauceDemo website
    When the user logs in with "standard_user" and "secret_sauce"
    Then the inventory page should be displayed