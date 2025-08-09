package lesson18;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By signInButton = By.xpath("//button[contains(text(),'Sign in')]");
    private By errorMessage = By.xpath("//div[@role='alert']"); // Adjust if alert is shown differently

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage open() throws InterruptedException {
        driver.get("https://qa-course-01.andersenlab.com/login"); // change to your app's login URL
        Thread.sleep(1000);
        return this;
    }

    public LoginPage enterEmail(String email) throws InterruptedException {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        Thread.sleep(500);
        return this;
    }

    public LoginPage enterPassword(String password) throws InterruptedException {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        Thread.sleep(500);
        return this;
    }

    public void clickLogin() throws InterruptedException {
        driver.findElement(signInButton).click();
        Thread.sleep(1500);
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
