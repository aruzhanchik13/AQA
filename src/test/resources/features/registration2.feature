Feature: Registration validation

  Scenario: Unsuccessful registration with invalid data
    Given I am on the registration page
    When I enter invalid registration details
    And I submit the registration form
    Then I should see validation error messages