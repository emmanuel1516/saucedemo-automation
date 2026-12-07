Feature: SauceDemo checkout

  Scenario Outline: UC-1 Checkout with a single product
    Given the user opens the SauceDemo website
    When the user logs in with "standard_user" and "secret_sauce"
    And the user adds "<product>" to the cart
    And the user opens the cart
    Then the cart should contain "<product>"
    When the user proceeds to checkout
    And the user enters "John", "Doe" and "12345"
    And the user finishes the checkout
    Then the confirmation message should be "Thank you for your order!"

    Examples:
      | product               |
      | Sauce Labs Backpack   |

  Scenario Outline: UC-2 Checkout with multiple products
    Given the user opens the SauceDemo website
    When the user logs in with "standard_user" and "secret_sauce"
    And the user adds "<firstProduct>" to the cart
    And the user adds "<secondProduct>" to the cart
    And the user opens the cart
    Then the cart should contain "<firstProduct>"
    And the cart should contain "<secondProduct>"
    When the user proceeds to checkout
    And the user enters "John", "Doe" and "12345"
    Then the checkout prices should be correct
    When the user finishes the checkout
    Then the confirmation message should be "Thank you for your order!"

    Examples:
      | firstProduct        | secondProduct         |
      | Sauce Labs Backpack | Sauce Labs Bike Light |