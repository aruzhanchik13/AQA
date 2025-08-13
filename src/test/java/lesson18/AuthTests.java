package lesson18;



import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import lesson18.LoginPage;
import lesson18.RegistrationPage;

public class AuthTests {
    WebDriver driver;
    LoginPage loginPage;
    RegistrationPage registrationPage;

    @BeforeClass
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPage(driver);
        registrationPage = new RegistrationPage(driver);
        Thread.sleep(1000);
    }

    @AfterMethod
    public void teardown() throws InterruptedException {
        Thread.sleep(1000);
        driver.quit();
    }
    @Description("This is tests for authentication")
    @Epic("Epic 1.1")
    // TU01
    @Test
    public void testValidLogin() throws InterruptedException {
        loginPage.open();
        Thread.sleep(1000);
        loginPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        loginPage.enterPassword("Sample@123");
        Thread.sleep(500);
        loginPage.clickLogin();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // TU02
    @Test
    public void testInvalidPassword() throws InterruptedException {
        loginPage.open();
        Thread.sleep(1000);
        loginPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        loginPage.enterPassword("Wrong@123");
        Thread.sleep(500);
        loginPage.clickLogin();
        Thread.sleep(2000);
        Assert.assertEquals(loginPage.getErrorMessage(), "Email or password is not valid");
    }

    // TU03
    @Test
    public void testInvalidEmailFormat() throws InterruptedException {
        loginPage.open();
        Thread.sleep(1000);
        loginPage.enterEmail("wrong@!");
        Thread.sleep(500);
        loginPage.enterPassword("Sample@123");
        Thread.sleep(500);
        loginPage.clickLogin();
        Thread.sleep(2000);
        Assert.assertEquals(loginPage.getErrorMessage(), "\n" +
                "Invalid email address");
    }

    // TU04
    @Test
    public void testEmptyFirstNameRegistration() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("");
        Thread.sleep(500);
        registrationPage.enterLastName("Smith");
        Thread.sleep(500);
        registrationPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Required");
    }

    // TU05
    @Test
    public void testSpecialCharactersInFirstName() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("@#!");
        Thread.sleep(500);
        registrationPage.enterLastName("Smith");
        Thread.sleep(500);
        registrationPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Only alphabetic characters allowed");
    }

    // TU06
    @Test
    public void testEmptyLastNameRegistration() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("John");
        Thread.sleep(500);
        registrationPage.enterLastName("");
        Thread.sleep(500);
        registrationPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Required");
    }

    // TU07
    @Test
    public void testSpecialCharactersInLastName() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("John");
        Thread.sleep(500);
        registrationPage.enterLastName("@#!");
        Thread.sleep(500);
        registrationPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Only alphabetic characters allowed");
    }

    // TU08
    @Test
    public void testInvalidEmailInRegistration() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("John");
        Thread.sleep(500);
        registrationPage.enterLastName("Smith");
        Thread.sleep(500);
        registrationPage.enterEmail("wrong@!");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Invalid email address");
    }

    // TU09
    @Test
    public void testShortPasswordInRegistration() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("John");
        Thread.sleep(500);
        registrationPage.enterLastName("Smith");
        Thread.sleep(500);
        registrationPage.enterEmail("sample@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertEquals(registrationPage.getErrorMessage(), "Minimum 8 characters");
    }

    // TU10
    @Test
    public void testSuccessfulRegistration() throws InterruptedException {
        registrationPage.open();
        Thread.sleep(1000);
        registrationPage.enterFirstName("John");
        Thread.sleep(500);
        registrationPage.enterLastName("Smith");
        Thread.sleep(500);
        registrationPage.enterEmail("newuser" + System.currentTimeMillis() + "@gmail.com");
        Thread.sleep(500);
        registrationPage.enterPassword("Password123");
        Thread.sleep(500);
        registrationPage.clickRegister();
        Thread.sleep(2000);
        Assert.assertTrue(driver.getCurrentUrl().contains("login"));
    }
}
