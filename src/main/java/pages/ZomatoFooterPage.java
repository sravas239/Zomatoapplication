package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.List;

public class ZomatoFooterPage {
    WebDriver driver;
    WebDriverWait wait;

    // All About Zomato links under footer
    @FindBy(xpath = "//footer//*[contains(text(),'About Zomato')]/following::a")
    private List<WebElement> aboutLinks;
    
    @FindBy(xpath = "//footer//a")
    private List<WebElement> allFooterLinks;

   

    public ZomatoFooterPage(WebDriver driver2) {
        this.driver = driver2;
        this.wait = new WebDriverWait(driver2, Duration.ofSeconds(10));
        PageFactory.initElements(driver2, this);
    }

    public ZomatoFooterPage(WebDriverManager driver2) {
		// TODO Auto-generated constructor stub
	}

	// Scroll to footer
    public void scrollToFooter() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("window.scrollTo(0, document.body.scrollHeight)");
        // Wait for links to be visible
        wait.until(ExpectedConditions.visibilityOfAllElements(aboutLinks));
    }

    // Click a footer link by text
    public void clickFooterLink(String linkName) {
        wait.until(ExpectedConditions.visibilityOfAllElements(aboutLinks));
        for (WebElement link : aboutLinks) {
            if (link.getText().trim().equalsIgnoreCase(linkName.trim())) {
                wait.until(ExpectedConditions.elementToBeClickable(link)).click();
                return;
            }
        }
        throw new RuntimeException("Link '" + linkName + "' not found under About Zomato footer.");
    }

	public void clickLearnMoreLink(String linkName) {
		// TODO Auto-generated method stub
		
	}

	public void clickForRestaurantsLink(String linkName) {
		// TODO Auto-generated method stub
		
	}

	public void navigateToZomato() {
		// TODO Auto-generated method stub
		
	}

	public void clickFooterLink(String section, String linkName) {
		// TODO Auto-generated method stub
		
	}
}
