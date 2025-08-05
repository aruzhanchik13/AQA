package lesson17;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;

import static org.testng.Assert.assertTrue;

public class DragAndDropTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        actions = new Actions(driver);
        driver.manage().window().maximize();

        login();
        navigateToDragAndDropPage();
    }

    private void login() {
        driver.get("https://qa-course-01.andersenlab.com/login");
        driver.findElement(By.name("email")).sendKeys("aruzhanhik13@gmail.com");
        driver.findElement(By.name("password")).sendKeys("sasalele");
        driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click();

    }

    private void navigateToDragAndDropPage() {
        WebElement aqaPracticeMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'my-auto') and contains(text(),'AQA Practice')]")));

        // Hover to open dropdown
        actions.moveToElement(aqaPracticeMenu).pause(1000).perform();

        WebElement dragDropOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(text(),'Drag & Drop') and contains(@class,'justify-center')]")));

        // Hover again before clicking
        actions.moveToElement(dragDropOption).pause(500).click().perform();

        wait.until(ExpectedConditions.urlContains("dragndrop"));
    }

    @Test
    public void testDragAndDrop() throws InterruptedException {
        // Small pause before interaction
        Thread.sleep(1000);
        performDragAndDrop("manual1", "target-manual1");
        performDragAndDrop("manual1", "target-manual1");
        Thread.sleep(1000);
        performDragAndDrop("manual2", "target-manual2");
        Thread.sleep(1000);
        performDragAndDrop("auto1", "target-auto1");
        Thread.sleep(1000);
        performDragAndDrop("auto2", "target-auto2");

        // Wait and click Finish
        WebElement finishButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("DragNDropPageFinishButton")));

        actions.moveToElement(finishButton).pause(300).click().perform();

        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),\"Congratulations! Let's test for the best!\")]")));

        assertTrue(message.isDisplayed(), "Success message not displayed.");
    }

    private void performDragAndDrop(String sourceId, String targetId) {
        WebElement source = wait.until(ExpectedConditions.elementToBeClickable(By.id(sourceId)));
        WebElement target = wait.until(ExpectedConditions.elementToBeClickable(By.id(targetId)));

        actions
                .clickAndHold(source)
                .pause(Duration.ofMillis(500))
                .moveToElement(target)
                .pause(Duration.ofMillis(500))
                .release()
                .build()
                .perform();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
