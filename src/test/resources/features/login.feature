Feature: Login Functionality

  Scenario: Login with valid credentials
    Given I open the login page
    When I enter email "aruzhanhik13@gmail.com" and password "sasalele"
    And I click the login button
    Then I should be redirected to the dashboard