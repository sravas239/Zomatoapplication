package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class FooterAboutPage {

    private final WebDriver driver;
    private final JavascriptExecutor js;

    // Section header - good anchor to ensure we scrolled properly
    @FindBy(xpath = "//footer//h6[contains(.,'ABOUT ZOMATO') or contains(.,'About Zomato')]")
    @CacheLookup
    private WebElement aboutSectionHeader;

    // About Zomato links
    @FindBy(xpath ="//p[normalize-space()='Who We Are']")
    @CacheLookup
    private WebElement lnkWhoWeAre;

    @FindBy(xpath = "//p[normalize-space()='Blog']")
    @CacheLookup
    private WebElement lnkBlog;

    @FindBy(xpath = "//p[normalize-space()='Work With Us']")
    @CacheLookup
    private WebElement lnkWorkWithUs;

    @FindBy(xpath= "//p[normalize-space()='Investor Relations']")
    @CacheLookup
    private WebElement lnkInvestorRelations;

    @FindBy(xpath= "//p[normalize-space()='Report Fraud']")
    @CacheLookup
    private WebElement lnkReportFraud;

    @FindBy(xpath ="//p[normalize-space()='Press Kit']")
    @CacheLookup
    private WebElement lnkPressKit;

    @FindBy(xpath ="//p[normalize-space()='Contact Us']")
    @CacheLookup
    private WebElement lnkContactUs;

    private final Map<String, WebElement> linkMap = new HashMap<>();

    public FooterAboutPage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);

        // Map visible names to elements for easy lookup
        linkMap.put("Who We Are", lnkWhoWeAre);
        linkMap.put("Blog", lnkBlog);
        linkMap.put("Work With Us", lnkWorkWithUs);
        linkMap.put("Investor Relations", lnkInvestorRelations);
        linkMap.put("Report Fraud", lnkReportFraud);
        linkMap.put("Press Kit", lnkPressKit);
        linkMap.put("Contact Us", lnkContactUs);
    }

    public void scrollToFooter() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        try {
            js.executeScript("arguments[0].scrollIntoView(true);", aboutSectionHeader);
        } catch (Exception ignored) {}
    }

    public void clickAboutLink(String linkName) {
        WebElement el = linkMap.get(linkName);
        if (el == null) {
            throw new IllegalArgumentException("Unknown About Zomato link: " + linkName);
        }
        waitForClickable(el).click();
    }

    private WebElement waitForClickable(WebElement el) {
        long end = System.currentTimeMillis() + 7000;
        while (System.currentTimeMillis() < end) {
            try {
                if (el.isDisplayed() && el.isEnabled()) return el;
            } catch (StaleElementReferenceException ignored) {}
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        }
        return el; // fallback
    }

	public void clickFooterLink(String linkName) {
		// TODO Auto-generated method stub
		
	}
}
