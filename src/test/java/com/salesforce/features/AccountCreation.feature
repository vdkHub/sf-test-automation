Feature: Account Creation
  Background:
    Given User opens Salesforce login url
    When User enters valid credentials
    Then User should be logged in successfully
    And User chooses "Sales" from App Launcher

  Scenario Outline: Creation of New Account in Salesforce
    Given User clicks on "Accounts" Tab
    When User clicks on New Button in "Accounts" Tab
#    Then User creates new Account by populating mandatory fields
    Then User creates new Account by populating "<Account Name>" and "<Rating>" fields
    And User clicks on Save Button in "Accounts" Tab
    Examples:
      | Account Name    |  | Rating |
      | Automation Acc1 |  | Hot    |
      | Automation Acc2 |  | Cold   |
      | Automation Acc3 |  | Warm   |