Feature: Social links on Zomato India Home Page

  As a visitor to the Zomato India website
  I want to click on social icons
  So that I am redirected to their respective social pages

  Background:
    Given I am on the Zomato India home page

  @FooterSocialLinks
  Scenario Outline: Verify footer social media links
    When I click the "<platform>" social link
    Then I should be redirected to "<expectedUrl>"

    Examples:
      | platform  | expectedUrl      |
      | LinkedIn  | linkedin.com     |
      | Instagram | instagram.com    |
      | X         | x.com            |
      | YouTube   | youtube.com      |
      | Facebook  | facebook.com     |
