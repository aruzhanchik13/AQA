package lesson17;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AlertsAndFramesTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    @Before
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        actions = new Actions(driver);
        driver.manage().window().maximize();

        login();
        navigateToAlertsPage();
    }

    private void login() {
        driver.get("https://qa-course-01.andersenlab.com/login");
        driver.findElement(By.name("email")).sendKeys("aruzhanhik13@gmail.com");
        driver.findElement(By.name("password")).sendKeys("sasalele");
        driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click();
    }

    private void navigateToAlertsPage() {
        WebElement aqaPracticeMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'my-auto') and contains(text(),'AQA Practice')]")));

        actions.moveToElement(aqaPracticeMenu).pause(1000).perform();

        WebElement actionsalertsOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Actions, Alerts & Iframes') and contains(@class,'justify-center')]")));

        actions.moveToElement(actionsalertsOption).pause(500).click().perform();

        wait.until(ExpectedConditions.urlContains("/actions"));
    }

    @Test
    public void testAlertsWithTextSelectors() throws InterruptedException {
        // Переключаемся в iframe
        WebElement iframe = wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("iframe")));
        driver.switchTo().frame(iframe);

        // 1. Confirm Alert (по ID)
        WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("AlertButton")));
        confirmBtn.click();
        //Alert alert1 = wait.until(ExpectedConditions.alertIsPresent());
        //assertEquals("You have called alert!", alert1.getText());
      //  alert1.accept();
       // assertTrue(wait.until(ExpectedConditions.textToBePresentInElementLocated(
        //        By.xpath("//div[contains(text(),'successfully enrolled')]"), "successfully enrolled")));

        Thread.sleep(2000);

        // 2. Get Discount (по тексту кнопки)
        WebElement discountBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(text())='Get Discount']")));
        actions.doubleClick(discountBtn).perform();
        Alert alert2 = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Are you sure you want to apply the discount?", alert2.getText());
        alert2.accept();
        assertTrue(wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(text(),'10% discount')]"), "10% discount")));

        Thread.sleep(2000);

        // 3. Cancel course (по тексту кнопки)
        WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(text())='Cancel course']")));
        cancelBtn.click();
        Alert alert3 = wait.until(ExpectedConditions.alertIsPresent());
        assertEquals("Here you may describe a reason why you are cancelling your registration (or leave this field empty).",
                alert3.getText());
        alert3.sendKeys("Test");
        alert3.accept();
        assertTrue(wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.xpath("//div[contains(text(),'Test')]"), "Test")));

        Thread.sleep(2000);

        // 4. Finish button (по тексту)
        WebElement finishBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space(text())='Finish']")));
        finishBtn.click();

        Thread.sleep(3000);
    }


    @After
    public void tearDown() {
        driver.quit();
    }
}
