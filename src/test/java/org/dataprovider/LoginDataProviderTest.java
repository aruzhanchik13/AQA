package org.dataprovider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.*;

public class LoginDataProviderTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://qa-course-01.andersenlab.com/");
        driver.manage().window().maximize();
    }

    @DataProvider(name = "users")
    public Object[][] loginData() {
        return new Object[][] {
                {"aruzhanhik13@gmail.com", "sasalele"},
                {"aruzhanchik10@gmail.com", "sasalele"},
                {"aruzhanchik9@gmail.com", "sasalele"}
        };
    }

    @Test(dataProvider = "users")
    public void testLoginWithDataProvider(String email, String password) {



        // Enter credentials
        driver.findElement(By.name("email")).sendKeys(email);
        driver.findElement(By.name("password")).sendKeys(password);

        // Submit form
        driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click();

        // 4. Verify login by checking visibility of "Sign Out" button
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement signOutButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='my-auto' and contains(text(),'Sign Out')]")
        ));

        assertTrue(signOutButton.isDisplayed(),
                "Login failed for user: " + email + ". 'Sign Out' button not visible."); // Logout for next test
        driver.findElement(By.linkText("Logout")).click();
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}