Feature: Contact Creation
  Background:
    Given User opens Salesforce login url
    When User enters valid credentials
    Then User should be logged in successfully
    And User chooses "Sales" from App Launcher

  Scenario: Creation of New Contact in Salesforce
    Given User clicks on "Contacts" Tab
    When User clicks on New Button in "Contacts" Tab
    Then User creates new Contact by populating mandatory fields
    And User clicks on Save Button in "Contacts" Tab