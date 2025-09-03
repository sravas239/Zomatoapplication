package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;

public class FooterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Footer section headings
    @FindBy(xpath = "//h4[contains(text(),'ABOUT ZOMATO')]")
    private WebElement aboutZomatoHeading;
    
    @FindBy(xpath = "//h4[contains(text(),'ZOMAVERSE')]")
    private WebElement zomaverseHeading;
    
    @FindBy(xpath = "//h4[contains(text(),'FOR RESTAURANTS')]")
    private WebElement forRestaurantsHeading;
    
    @FindBy(xpath = "//h4[contains(text(),'LEARN MORE')]")
    private WebElement learnMoreHeading;

    // Country and language
    @FindBy(xpath = "//footer//*[contains(text(),'India')]")
    private WebElement countryElement;
    
    @FindBy(xpath = "//footer//*[contains(text(),'English')]")
    private WebElement languageElement;

    // App store links
    @FindBy(xpath = "//footer//a[contains(text(),'Download on the App Store')]")
    private WebElement appStoreLink;
    
    @FindBy(xpath = "//footer//a[contains(text(),'GET IT ON Google Play')]")
    private WebElement googlePlayLink;

    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void scrollToFooter() {
        // Scroll to the bottom of the page
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        wait.until(ExpectedConditions.visibilityOf(aboutZomatoHeading));
    }

    public List<String> getSectionLinks(String sectionName) {
        WebElement sectionHeading;
        
        switch(sectionName.toUpperCase()) {
            case "ABOUT ZOMATO":
                sectionHeading = aboutZomatoHeading;
                break;
            case "ZOMAVERSE":
                sectionHeading = zomaverseHeading;
                break;
            case "FOR RESTAURANTS":
                sectionHeading = forRestaurantsHeading;
                break;
            case "LEARN MORE":
                sectionHeading = learnMoreHeading;
                break;
            default:
                throw new IllegalArgumentException("Invalid section name: " + sectionName);
        }
        
        // Get all links under this section
        List<WebElement> linkElements = sectionHeading.findElements(
            By.xpath("./following-sibling::ul//a"));
        
        List<String> linkTexts = new ArrayList<>();
        for (WebElement link : linkElements) {
            linkTexts.add(link.getText().trim());
        }
        
        return linkTexts;
    }

    public String getCountryText() {
        return wait.until(ExpectedConditions.visibilityOf(countryElement)).getText();
    }

    public String getLanguageText() {
        return wait.until(ExpectedConditions.visibilityOf(languageElement)).getText();
    }

    public boolean isAppStoreLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(appStoreLink)).isDisplayed();
    }

    public boolean isGooglePlayLinkDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(googlePlayLink)).isDisplayed();
    }

	public void clickFooterLink(String string, String linkName) {
		// TODO Auto-generated method stub
		
	}

	
}
