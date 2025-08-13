package lesson19;



import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.*;
        import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

@Epic("User Authentication and Registration")
public class AllureTests {
    WebDriver driver;
    AllureLoginPage loginPage;
    AllureRegistrationPage registrationPage;

    @BeforeClass
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
        Log.info("WebDriver setup complete");
    }

    @BeforeMethod
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new AllureLoginPage(driver);
        registrationPage = new AllureRegistrationPage(driver);
        Thread.sleep(1000);
    }

    @AfterMethod
    public void teardown() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
        Log.info("Browser closed");
    }

    @Test(description = "Valid login test")
    @Feature("Login")
    @Story("Valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testValidLogin() throws InterruptedException {
        loginPage.open()
                .enterEmail("sample@gmail.com")
                .enterPassword("Sample@123")
                .clickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    @Test(description = "Invalid password test")
    @Feature("Login")
    @Story("Invalid password")
    public void testInvalidPassword() throws InterruptedException {
        loginPage.open()
                .enterEmail("sample@gmail.com")
                .enterPassword("Wrong@123")
                .clickLogin();
        Assert.assertEquals(loginPage.getErrorMessage(), "Email or password is not valid");
    }

    @Test(description = "Invalid email format login test")
    @Feature("Login")
    @Story("Invalid email format")
    public void testInvalidEmailFormat() throws InterruptedException {
        loginPage.open()
                .enterEmail("wrong@!")
                .enterPassword("Sample@123")
                .clickLogin();
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid email address");
    }

    @Test(description = "Empty first name in registration")
    @Feature("Registration")
    public void testEmptyFirstNameRegistration() throws InterruptedException {
        registrationPage.open()
                .enterFirstName("")
                .enterLastName("Smith")
                .enterEmail("sample@gmail.com")
                .enterPassword("Password123")
                .clickRegister();
        Assert.assertEquals(registrationPage.getErrorMessage(), "Required");
    }


}
