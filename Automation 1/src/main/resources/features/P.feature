Feature: P.feature

  Background:
    Given user on login page

  @BBonus1
  Scenario Outline: user enter valid username and password
    When user logs in with Username "<User>" and Password "<Pass>"
    Then User add first product to cart
    And add second product to cart
    And proceed to checkout
    And User logout
    And close browser

    Examples:
      | User            | Pass         |
      | standard_user   | secret_sauce |

