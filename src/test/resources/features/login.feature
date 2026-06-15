Feature: Login Feature

  @smoke
  Scenario: Valid login
    Given user is on login page
    When user enters valid credentials
    Then user should see home page

  @negative
  Scenario: Invalid login
    Given user is on login page
    When user enters invalid credentials
    Then login should fail