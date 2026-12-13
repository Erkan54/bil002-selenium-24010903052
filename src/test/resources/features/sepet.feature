Feature: Product selection and basket management
  Background:
    Given I am shopping as a standard demo user

  Scenario: A selected fleece is shown in the basket
    When I add "Sauce Labs Fleece Jacket" to my basket
    Then the basket badge shows 1 products
    When I open my basket
    Then the basket contains exactly "Sauce Labs Fleece Jacket"

  Scenario: Removing the last product empties the basket
    When I add "Sauce Labs Onesie" to my basket
    And I open my basket
    And I remove "Sauce Labs Onesie" from my basket
    Then my basket is empty

  Scenario: Increasing price sorting orders the complete catalogue
    When I sort products by increasing price
    Then all product prices are in increasing order
