package lesson20;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

import static org.junit.Assert.assertTrue;

public class StepDefinitions {

    WebDriver driver;
    WebDriverWait wait;

    @Given("I open the login page")
    public void i_am_on_the_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://qa-course-01.andersenlab.com/login");
    }

    @When("I enter email {string} and password {string}")
    public void i_enter_email_and_password(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        driver.findElement(By.xpath("//button[contains(text(), 'Sign in')]")).click();
    }

    @Then("I should be redirected to the dashboard")
    public void i_should_be_redirected_to_dashboard() {
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
        driver.quit();
    }

    // Registration steps
    @Given("I am on the registration page")
    public void i_am_on_the_registration_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://qa-course-01.andersenlab.com/registration");
    }

    @When("I enter valid registration details")
    public void i_enter_valid_registration_details() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));

        // Generate unique email to avoid duplicate registration issues
        String timestamp = String.valueOf(System.currentTimeMillis());
        String email = "test" + timestamp + "@example.com";

        driver.findElement(By.name("firstName")).sendKeys("TestUser");
        driver.findElement(By.name("lastName")).sendKeys("TestLastName");
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys("Password123!");
        driver.findElement(By.name("Confirm Password")).sendKeys("Password123!");
    }

    @When("I enter invalid registration details")
    public void i_enter_invalid_registration_details() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));

        driver.findElement(By.name("firstName")).sendKeys(" ");
        driver.findElement(By.name("lastName")).sendKeys(" ");
        driver.findElement(By.name("email")).sendKeys("invalid-email");
        driver.findElement(By.name("password")).sendKeys("short");
        driver.findElement(By.name("Confirm Password")).sendKeys("mismatch");
    }

    @When("I submit the registration form")
    public void i_submit_the_registration_form() {
        driver.findElement(By.xpath("//button[contains(text(), 'Sign up')]")).click();
    }

    @Then("I should see the Sign In page")
    public void i_should_see_the_sign_in_page() {
        String expectedUrl = "https://qa-course-01.andersenlab.com/login";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals("Not on the Sign In page!", expectedUrl, actualUrl);

        driver.quit();
    }

    @Then("I should see validation error messages")
    public void i_should_see_validation_error_messages() {
        // Wait for error messages to appear
        wait.until(d -> d.findElements(
                By.xpath("//*[contains(text(), 'Required') or contains(text(), 'Invalid email address') or contains(text(), 'Minimum 8 characters')]")).size() > 0);

        List<WebElement> errorMessages = driver.findElements(
                By.xpath("//*[contains(@class, 'error') or contains(@class, 'invalid') or contains(text(), 'Required')]"));

        assertTrue("No validation errors found. Found: " + errorMessages.size(), errorMessages.size() > 0);
        driver.quit();
    }
}