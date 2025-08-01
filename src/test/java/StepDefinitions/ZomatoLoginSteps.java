package StepDefinitions;

import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;

public class ZomatoLoginSteps {
    WebDriver driver;
    WebDriverWait wait;

    @Given("User is on Zomato login page")
    public void zomato_login() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://www.zomato.com/india");

        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Log in']")));
        loginButton.click();
        Thread.sleep(2000); // To allow iframe to load
    }

    @When("User enters valid Email and click on send otp")
    public void enter_Email() throws InterruptedException {
        WebElement iframe1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("auth-login-ui")));
        driver.switchTo().frame(iframe1);

        WebElement emailBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[@aria-label='Continue with Email']")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", emailBtn);
    }

    @When("User send otp")
    public void user_send_otp() throws InterruptedException {
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[type='text']")));
        emailField.sendKeys("sravani08.guduru@gmail.com");

        WebElement sendOtpBtn = driver.findElement(By.xpath("//button[contains(., 'Send One Time Password')]"));
        sendOtpBtn.click();
    }

    @And("User manually verifies the OTP")
    public void user_manually_verify_otp() throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter OTP here: ");
        String otp = sc.nextLine();
        Thread.sleep(1000); // Allow time for input
    }


    @Then("User should be successfully login")
    public void successfully_login() {
        driver.switchTo().defaultContent();
        System.out.println("Login process completed.");
        driver.quit();
    }
}
