Feature: Test Salesforce login feature
  @test
  Scenario: Verify whether the user is able to login to Salesforce with valid credentials
    Given User opens Salesforce login url
    When User enters valid credentials
    Then User should be logged in successfully
#  Scenario: Verify whether the error is displayed when invalid credentials are entered
#    Given User opens Salesforce login url
#    When User enters invalid credentials
#    Then User should see an error message