Feature: Zomato User Registration

  Scenario: User signs up with valid data
    Given User is on Zomato registration page
    When User enters valid Name, Email and click on create account
    And User Verify the otp
    Then User should be successfully registered
