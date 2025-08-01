Feature: Add Restaurant

  Scenario: User adds a restaurant by selecting a city
    Given User is on Zomato India city selection page
    When User clicks on "Tirupati Restaurants"
    Then The Tirupati restaurant listing page should be displayed
