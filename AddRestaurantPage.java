package pages;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddRestaurantPage {
    WebDriver driver;

    public AddRestaurantPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCity(String cityName) {
        List<WebElement> cities = driver.findElements(By.cssSelector("a[href*='/']"));
        for (WebElement city : cities) {
            if (city.getText().trim().equalsIgnoreCase(cityName)) {
                city.click();
                break;
            }
        }
    }
}

