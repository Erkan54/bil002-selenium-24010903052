Feature: Demo order validation and completion
  Background:
    Given my basket contains a backpack and a bike light
    When I begin checkout

  Scenario: Two product order has a correct subtotal and completes
    When I provide delivery details "Deniz", "Test", "54050"
    Then the order subtotal is 39.98 and total includes the displayed tax
    When I confirm my order
    Then I see the order confirmation

  Scenario Outline: Missing delivery information prevents checkout
    When I provide delivery details "<first>", "<last>", "<postal>"
    Then the checkout error contains "<message>"
    Examples:
      | first | last | postal | message                 |
      |       | Test | 54050  | First Name is required  |
      | Deniz |      | 54050  | Last Name is required   |
      | Deniz | Test |        | Postal Code is required |

  Scenario: Cancelling delivery entry preserves both products
    When I cancel checkout
    Then both selected products remain in my basket
