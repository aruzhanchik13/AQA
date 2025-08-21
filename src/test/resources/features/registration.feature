Feature: Registration functionality

  Scenario: Successful registration with valid data
    Given I am on the registration page
    When I enter valid registration details
    And I submit the registration form
    Then I should see the Sign In page