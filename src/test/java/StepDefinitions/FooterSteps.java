package StepDefinitions;
import io.cucumber.java.en.*;
import pages.FooterPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.After;
import org.junit.Assert;
import java.time.Duration;
import java.util.List;


public class FooterSteps {
    private WebDriver driver;
    private FooterPage footerPage;
    private static final String ZOMATO_URL = "https://www.zomato.com/india";

    @Given("I am on the Zomato homepage")
    public void navigateToZomatoHomepage() {
       
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(ZOMATO_URL);
        footerPage = new FooterPage(driver);
    }

    @When("I scroll to the footer")
    public void scrollToFooter() {
        footerPage.scrollToFooter();
    }

    @Then("I should see the {string} section with the following links:")
    public void verifySectionLinks(String sectionName, io.cucumber.datatable.DataTable dataTable) {
        List<String> expectedLinks = dataTable.asList();
        List<String> actualLinks = footerPage.getSectionLinks(sectionName);
        
        Assert.assertEquals("Links in " + sectionName + " section don't match", 
                          expectedLinks, actualLinks);
    }

    @Then("I should see the country as {string}")
    public void verifyCountry(String expectedCountry) {
        String actualCountry = footerPage.getCountryText();
        Assert.assertTrue("Country doesn't match. Expected: " + expectedCountry + ", Actual: " + actualCountry,
                         actualCountry.contains(expectedCountry));
    }

    @Then("I should see the language as {string}")
    public void verifyLanguage(String expectedLanguage) {
        String actualLanguage = footerPage.getLanguageText();
        Assert.assertTrue("Language doesn't match. Expected: " + expectedLanguage + ", Actual: " + actualLanguage,
                         actualLanguage.contains(expectedLanguage));
    }

    @Then("I should see the {string} link")
    public void verifyAppStoreLink(String linkText) {
        boolean isDisplayed;
        
        if (linkText.equals("Download on the App Store")) {
            isDisplayed = footerPage.isAppStoreLinkDisplayed();
        } else if (linkText.equals("GET IT ON Google Play")) {
            isDisplayed = footerPage.isGooglePlayLinkDisplayed();
        } else {
            throw new IllegalArgumentException("Unknown link text: " + linkText);
        }
        
        Assert.assertTrue(linkText + " link is not displayed", isDisplayed);
    }
    
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}