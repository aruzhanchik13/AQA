package lesson19;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

    public class AllureLoginPage {
    private WebDriver driver;

    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[contains(text(),'Login')]");
    private By errorMessage = By.xpath("//div[@role='alert']");

    public AllureLoginPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open login page")
    public AllureLoginPage open() throws InterruptedException {
        Log.info("Opening login page");
        driver.get("https://qa-course-01.andersenlab.com/login");
        Thread.sleep(1000);
        return this;
    }

    @Step("Enter email: {email}")
    public AllureLoginPage enterEmail(String email) throws InterruptedException {
        Log.info("Entering email: " + email);
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter password")
    public AllureLoginPage enterPassword(String password) throws InterruptedException {
        Log.info("Entering password");
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        Thread.sleep(500);
        return this;
    }

    @Step("Click login button")
    public void clickLogin() throws InterruptedException {
        Log.info("Clicking login button");
        driver.findElement(loginButton).click();
        Thread.sleep(1500);
    }

    @Step("Get login error message")
    public String getErrorMessage() {
        String message = driver.findElement(errorMessage).getText();
        Log.info("Error message: " + message);
        return message;
    }
}
