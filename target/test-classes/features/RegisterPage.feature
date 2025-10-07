@tag
Feature: RegisterPage feature

  @registerpage
  Scenario: To verify title of register page
    Given I click on skip-sign-in button on url
    Then I validate page title as "Register"
    
  @registerpage
  Scenario: To verify automation demo site is visible
    Given I click on skip-sign-in button on url
    Then I validate automation demo site is displayed
