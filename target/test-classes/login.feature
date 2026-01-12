@LoginFeature
Feature: OrangeHRM Login

  @TC001Login
  Scenario: Valid Login
    Given user opens the application
    When user enters username "sureshit" and password "sureshit"
    Then user should login successfully
    And user closes the application

  @TC002Logout
  Scenario: Valid Logout
    Given user opens the application
    When user enters username "sureshit" and password "sureshit"
    And user clicks on logout
    Then user should logout successfully
    And user closes the application
