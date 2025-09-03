package StepDefinitions;

import io.cucumber.java.en.*;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class ZomatoFooterSteps {

    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Given("User launches the Zomato website {string}")
    public void user_launches_the_zomato_website(String url) {
        driver.get(url);
    }

    @Given("User scrolls down to the footer section")
    public void user_scrolls_down_to_the_footer_section() throws InterruptedException {
        Thread.sleep(2000); // wait for page load
        ((JavascriptExecutor) driver)
            .executeScript("window.scrollTo(0, document.body.scrollHeight);");
        Thread.sleep(1000);
    }

    @When("User clicks on {string} link under About Zomato")
    public void user_clicks_on_link_under_about_zomato(String linkName) {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText(linkName))).click();
    }

    @When("User clicks on {string} link under {string}")
    public void user_clicks_on_link_under_section(String linkName, String section) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Build a case-insensitive XPath
        String xpath = String.format("//a[contains(translate(normalize-space(), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), '%s')]",
                                     linkName.toLowerCase());

        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

        // Scroll into view first
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);

        try {
            // Try normal click
            wait.until(ExpectedConditions.elementToBeClickable(link)).click();
        } catch (Exception e) {
            // JS fallback click if normal click fails
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        }
    }



    @Then("User should be redirected to a page with URL containing {string}")
    public void user_should_be_redirected_to_a_page_with_url_containing(String expectedUrl) throws InterruptedException {
        Thread.sleep(2000); // wait for redirection
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains(expectedUrl),
            "Expected URL to contain: " + expectedUrl + " but got: " + currentUrl);
    }
}
