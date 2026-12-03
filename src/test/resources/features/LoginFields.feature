Feature: Verify GitHub login fields

  @GitHubLogin
  Scenario: Verify login and password fields
    Given I navigate to GitHub login page
    Then I check that the login field is visible
    And I enter username "testuser123"
    Then I check that the password field is visible
    And I enter password "dummyPassword123"