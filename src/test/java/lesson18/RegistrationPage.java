package lesson18;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {
    private WebDriver driver;

    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By dateOfBirthField = By.name("dateOfBirth");
    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By confirmPasswordField = By.name("passwordConfirmation");
    private By submitButton = By.xpath("//button[contains(text(),'Submit')]");
    private By errorMessage = By.xpath("//div[@role='alert']"); // Adjust if alert is different

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    public RegistrationPage open() throws InterruptedException {
        driver.get("https://qa-course-01.andersenlab.com/registration"); // change to your app's registration URL
        Thread.sleep(1000);
        return this;
    }

    public RegistrationPage enterFirstName(String firstName) throws InterruptedException {
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
        Thread.sleep(500);
        return this;
    }

    public RegistrationPage enterLastName(String lastName) throws InterruptedException {
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
        Thread.sleep(500);
        return this;
    }

    public RegistrationPage enterDateOfBirth(String dob) throws InterruptedException {
        driver.findElement(dateOfBirthField).clear();
        driver.findElement(dateOfBirthField).sendKeys(dob);
        Thread.sleep(500);
        return this;
    }

    public RegistrationPage enterEmail(String email) throws InterruptedException {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        Thread.sleep(500);
        return this;
    }

    public RegistrationPage enterPassword(String password) throws InterruptedException {
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        Thread.sleep(500);
        return this;
    }

    public RegistrationPage enterConfirmPassword(String confirmPassword) throws InterruptedException {
        driver.findElement(confirmPasswordField).clear();
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
        Thread.sleep(500);
        return this;
    }

    public void clickRegister() throws InterruptedException {
        driver.findElement(submitButton).click();
        Thread.sleep(1500);
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
