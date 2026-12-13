Feature: Demo customer access
  Scenario: Standard customer reaches the catalogue
    Given the demo login page is open
    When I log in as "standard_user" with password "secret_sauce"
    Then the product catalogue is displayed

  Scenario Outline: Invalid credentials explain the reason for rejection
    Given the demo login page is open
    When I log in as "<user>" with password "<password>"
    Then the login error contains "<message>"
    Examples:
      | user             | password     | message                                 |
      | locked_out_user  | secret_sauce | Sorry, this user has been locked out.    |
      | standard_user    | incorrect    | Username and password do not match      |
      |                  | secret_sauce | Username is required                    |
      | standard_user    |              | Password is required                    |

  Scenario: Logout returns the customer to login
    Given I am shopping as a standard demo user
    When I log out
    Then the login page is displayed
