Feature: Search for food items on Zomato

  Scenario: User searches for biryani in Gudur locality
    Given User is on the Zomato Gudur Locality page
    When User enters "biryani" in the search box
    And User selects the suggestion "Biryani - Delivery"
    Then The list of biryani restaurants should be displayed
