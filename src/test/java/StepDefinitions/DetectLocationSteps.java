package StepDefinitions;

import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.cucumber.java.en.*;

public class DetectLocationSteps {
    WebDriver driver;

    @Given("User opens Zomato with location permissions")
    public void open_zomato_with_location_permissions() {
        ChromeOptions options = new ChromeOptions();

        // Automatically allow geolocation
        options.addArguments("--use-fake-ui-for-media-stream");
        options.setExperimentalOption("prefs", new java.util.HashMap<String, Object>() {{
            put("profile.default_content_setting_values.geolocation", 1);
        }});

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.zomato.com/gudur/gudur-locality-restaurants?category=1&delivery_subzone=93413&place_name=Chennuru%20-%20II,%20%20India");
    }

    @When("User clicks on the location dropdown")
    public void click_on_location_dropdown() {
        WebElement locationInput = driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M20 5.42l-')]"));
        locationInput.click();
    }

    @When("User clicks on the Detect Current Location option")
    public void clickDetectCurrentLocation() {
        WebElement detectLocation = driver.findElement(By.xpath("//p[contains(text(),'Detect current location')]"));
        detectLocation.click();
    }

    @Then("User should see their current location set in the location box")
    public void verify_location_is_set() {
        WebElement locationBox = driver.findElement(By.xpath("//input[@placeholder='Chennuru - II, India']"));
        String currentLocation = locationBox.getAttribute("value");
        System.out.println("Detected Location: " + currentLocation);
        assert !currentLocation.isEmpty();
        driver.quit();
    }
}
