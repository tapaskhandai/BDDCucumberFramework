@tag
Feature: Login Feature

  @loginpage
  Scenario: To verify Title of Login page
    Then I validate page title as "Index"

  @loginpage
  Scenario: To verify email id for sign up textbox is displayed in login page
    Then I validate email id for sign up textbox is displayed
