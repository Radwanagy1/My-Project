Feature: N.feature

  Background:
    Given user on open login page

  @Bonus1,2
  Scenario Outline: user enter invalid username and password
    When user logs in with Username "<User>" and Password "<Pass>"
    And close the browser

    Examples:
      | User            | Pass         |
      | Standard        | 123456       |
      | locked_out_user | secret_sauce |

  @Bonus3
  Scenario Outline: Login with valid username and password and checkout with missing information
    When user logs in with Username "<User>" and Password "<Pass>"
    Then leave a checkout field blank and click continue
    And close the browser
    Examples:
      | User          | Pass         |
      | standard_user | secret_sauce |

  @Bonus4
  Scenario Outline: Login with valid username and password and remove item from cart
    When user logs in with Username "<User>" and Password "<Pass>"
    Then add a product and open cart and click remove
    And close the browser
    Examples:
      | User          | Pass         |
      | standard_user | secret_sauce |
