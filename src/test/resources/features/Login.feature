Feature: GitHub Login Page Validation

  Scenario: Validate GitHub login page

    Given I open the GitHub login page
    Then the GitHub login page should be displayed
    And the username field should be displayed
    And the password field should be displayed
    And the sign in button should be displayed