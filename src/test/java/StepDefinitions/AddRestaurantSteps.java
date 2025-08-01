package StepDefinitions;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import io.cucumber.java.en.*;
import pages.AddRestaurantPage;

public class AddRestaurantSteps {
    WebDriver driver;
    AddRestaurantPage restaurantPage;

    @Given("User is on Zomato India city selection page")
    public void user_on_city_selection_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.zomato.com/india");
        restaurantPage = new AddRestaurantPage(driver);
    }

    @When("User clicks on {string}")
    public void user_clicks_on_city(String cityName) {
        restaurantPage.clickCity(cityName);
    }

    @Then("The Tirupati restaurant listing page should be displayed")
    public void the_tirupati_restaurant_listing_page_should_be_displayed() {
        String expectedTitlePart = "tirupati";
        String actualTitle = driver.getTitle().toLowerCase();

        if (!actualTitle.contains(expectedTitlePart)) {
            throw new AssertionError("Expected Tirupati page, but got: " + actualTitle);
        }

        driver.quit();
    }

    }

