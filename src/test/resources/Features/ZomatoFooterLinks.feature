Feature: Verify Zomato footer links functionality on Zomato website

  Background:
    Given User launches the Zomato website "https://www.zomato.com/india"
    And User scrolls down to the footer section

  @AboutFooter
  Scenario Outline: Verify About Zomato link "<LinkName>" redirects correctly
    When User clicks on "<LinkName>" link under About Zomato
    Then User should be redirected to a page with URL containing "<ExpectedUrlContains>"

    Examples:
      | LinkName           | ExpectedUrlContains                                |
      | Who We Are         | https://www.eternal.com/our-businesses/zomato/    |
      | Blog               | https://blog.zomato.com/                           |
      | Work With Us       | https://www.eternal.com/careers/                  |
      | Investor Relations | https://www.eternal.com/investor-relations/       |
      | Report Fraud       | https://www.zomato.com/report-fraud               |
      | Press Kit          | https://blog.zomato.com/press-kit                 |
      | Contact Us         | https://www.zomato.com/contact                    |

  @FooterLinks
  Scenario Outline: Verify footer link "<LinkName>" under "<Section>" redirects correctly
    When User clicks on "<LinkName>" link under "<Section>"
    Then User should be redirected to a page with URL containing "<ExpectedUrlContains>"

    Examples:
    # Zomaverse
    | Section         | LinkName        | ExpectedUrlContains                    |
       | Zomaverse | zomato          |https://www.zomato.com/|
       | Zomaverse | blinkit          | https://blinkit.com/|
       | Zomaverse | district        | https://www.district.in/|
       | Zomaverse | feedingindia    | https://www.feedingindia.org/|
       | Zomaverse |hyperpure        | https://www.hyperpure.com/|
       | Zomaverse | zomato live     | https://www.district.in/|
       | Zomaverse | zomaland        | https://www.zomato.com/zomaland|  
       | Zomaverse | weatherunion    | https://www.weatherunion.com/|
        
        
      # FOR RESTAURANTS
      | Section         | LinkName        | ExpectedUrlContains                    |
      | For Restaurants | Partner With Us | https://www.zomato.com/partner-with-us|
      | For Restaurants | Apps For You    | https://play.google.com/store/apps/details?id=com.application.services.partner&hl=en_IN&gl=US          |

      # LEARN MORE
      | Section   | LinkName  | ExpectedUrlContains                     |
      | Learn More| Privacy   | https://www.zomato.com/policies/privacy/         |
      | Learn More| Security  |https://www.zomato.com/policies/security/       |
      | Learn More| Terms     | https://www.zomato.com/policies/terms-of-service|
