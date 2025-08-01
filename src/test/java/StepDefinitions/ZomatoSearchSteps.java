package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.*;
import pages.BaseClass;

import java.util.List;

public class ZomatoSearchSteps extends BaseClass {
    WebDriver driver = getDriver();

    @Given("User is on the Zomato Gudur Locality page")
    public void user_is_on_zomato_gudur_page() {
        driver.get("https://www.zomato.com/tirupati");
    }

    @When("User enters {string} in the search box")
    public void user_enters_in_search_box(String keyword) throws InterruptedException {
        WebElement searchBox = driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']"));
        searchBox.click();
        searchBox.sendKeys(keyword);
        Thread.sleep(2000); // wait for suggestion list
    }

    @When("User selects the suggestion {string}")
    public void user_selects_suggestion(String suggestion) throws InterruptedException {
        WebElement suggestionItem = driver.findElement(By.xpath("//p[normalize-space()='Biryani - Delivery']"));
        suggestionItem.click();
        Thread.sleep(3000); // wait for results to load
    }

    @Then("The list of biryani restaurants should be displayed")
    public void list_of_biryani_restaurants_should_be_displayed() {
        List<WebElement> restaurantCards = driver.findElements(By.xpath("//div[contains(@class,'sc-1mo3ldo-0')]//h4"));
        assert restaurantCards.size() > 0 : "No restaurants found!";
        driver.close();
    }
}
