Feature: Zomato Login Functionality

  Scenario: User logs into Zomato with email and OTP
    Given User is on Zomato login page
    When User enters valid Email and click on send otp
    And User send otp
     And User manually verifies the OTP
    Then User should be successfully login
