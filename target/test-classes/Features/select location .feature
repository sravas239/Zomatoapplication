Feature: Detect current location in Zomato

  Scenario: User detects their current location using GPS
    Given User opens Zomato with location permissions
    When User clicks on the location dropdown
    And User clicks on the Detect Current Location option
    Then User should see their current location set in the location box
