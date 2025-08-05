package lesson17;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.*;
import org.testng.Assert;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class SelectScenarioTest {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    @BeforeMethod
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        actions = new Actions(driver);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    public void testSelectScenario() {
        try {
            // 1. Login
            driver.get("https://qa-course-01.andersenlab.com/login");
            driver.findElement(By.name("email")).sendKeys("aruzhanhik13@gmail.com");
            driver.findElement(By.name("password")).sendKeys("sasalele");
            driver.findElement(By.xpath("//button[contains(text(),'Sign in')]")).click();

            // Wait for AQA Practice menu
            WebElement aqaPracticeMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'my-auto') and contains(text(),'AQA Practice')]")));

            // 2. Hover and click "Select" option
            actions.moveToElement(aqaPracticeMenu).pause(1000).perform();

            WebElement selectOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class,'justify-center') and contains(text(),'Select')]")));

            actions.moveToElement(selectOption).pause(500).click().perform();

            // 3. Wait for select page
            wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("select[data-lol='SelectCountry']")));

            // 4. Select Country
            Select countrySelect = new Select(driver.findElement(
                    By.cssSelector("select[data-lol='SelectCountry']")));
            countrySelect.selectByVisibleText("USA");

            // 5. Select Language
            Select languageSelect = new Select(driver.findElement(By.id("SelectLanguage")));
            languageSelect.selectByVisibleText("English");

            // 6. Select Type
            Select typeSelect = new Select(driver.findElement(
                    By.cssSelector("select[data-doubtful-but-ok='SelectType']")));
            typeSelect.selectByVisibleText("Testing");

            // 7. Select Dates
            LocalDate nextMonday = LocalDate.now().with(TemporalAdjusters.next(DayOfWeek.MONDAY));
            LocalDate endDate = nextMonday.plusWeeks(2);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

            WebElement startDateField = driver.findElement(By.cssSelector("input[data-calendar='1']"));
            startDateField.clear();
            startDateField.sendKeys(nextMonday.format(formatter));

            WebElement endDateField = driver.findElement(By.cssSelector("input[data-calendar='2']"));
            endDateField.clear();
            endDateField.sendKeys(endDate.format(formatter));

            // 8. Select Courses (multiselect via CTRL + Click)
            WebElement javaCourse = driver.findElement(By.xpath("//option[contains(text(),'AQA Java')]"));
            WebElement pythonCourse = driver.findElement(By.xpath("//option[contains(text(),'AQA Python')]"));

            actions.keyDown(Keys.CONTROL)
                    .click(javaCourse)
                    .click(pythonCourse)
                    .keyUp(Keys.CONTROL)
                    .build()
                    .perform();

            // 9. Click Search Button
            WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button[name='SelectPageSearchButton']")));

            actions.moveToElement(searchButton).pause(300).click().perform();

            // 10. Verify Result Message
            WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(text(),'Unfortunately, we did not find any courses')]")));

            Assert.assertTrue(message.isDisplayed(), "Expected message not displayed");
            Assert.assertEquals(message.getText(),
                    "Unfortunately, we did not find any courses matching your criteria",
                    "Message text doesn't match expected");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Test failed: " + e.getMessage());
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
