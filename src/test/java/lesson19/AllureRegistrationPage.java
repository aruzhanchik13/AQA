package lesson19;



import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AllureRegistrationPage {
    private WebDriver driver;

    private By firstNameField = By.name("firstName");
    private By lastNameField = By.name("lastName");
    private By dateOfBirthField = By.name("dateOfBirth");
    private By emailField = By.name("email");
    private By passwordField = By.name("password");
    private By confirmPasswordField = By.name("passwordConfirmation");
    private By submitButton = By.xpath("//button[contains(text(),'Submit')]");
    private By errorMessage = By.xpath("//div[@role='alert']");

    public AllureRegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open registration page")
    public AllureRegistrationPage open() throws InterruptedException {
        Log.info("Opening registration page");
        driver.get("https://qa-course-01.andersenlab.com/registration");
        Thread.sleep(1000);
        return this;
    }

    @Step("Enter first name: {firstName}")
    public AllureRegistrationPage enterFirstName(String firstName) throws InterruptedException {
        Log.info("Entering first name: " + firstName);
        driver.findElement(firstNameField).clear();
        driver.findElement(firstNameField).sendKeys(firstName);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public AllureRegistrationPage enterLastName(String lastName) throws InterruptedException {
        Log.info("Entering last name: " + lastName);
        driver.findElement(lastNameField).clear();
        driver.findElement(lastNameField).sendKeys(lastName);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter date of birth: {dob}")
    public AllureRegistrationPage enterDateOfBirth(String dob) throws InterruptedException {
        Log.info("Entering date of birth: " + dob);
        driver.findElement(dateOfBirthField).clear();
        driver.findElement(dateOfBirthField).sendKeys(dob);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter email: {email}")
    public AllureRegistrationPage enterEmail(String email) throws InterruptedException {
        Log.info("Entering email: " + email);
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter password")
    public AllureRegistrationPage enterPassword(String password) throws InterruptedException {
        Log.info("Entering password");
        driver.findElement(passwordField).clear();
        driver.findElement(passwordField).sendKeys(password);
        Thread.sleep(500);
        return this;
    }

    @Step("Enter confirm password")
    public AllureRegistrationPage enterConfirmPassword(String confirmPassword) throws InterruptedException {
        Log.info("Entering confirm password");
        driver.findElement(confirmPasswordField).clear();
        driver.findElement(confirmPasswordField).sendKeys(confirmPassword);
        Thread.sleep(500);
        return this;
    }

    @Step("Click register button")
    public void clickRegister() throws InterruptedException {
        Log.info("Clicking register button");
        driver.findElement(submitButton).click();
        Thread.sleep(1500);
    }

    @Step("Get registration error message")
    public String getErrorMessage() {
        String message = driver.findElement(errorMessage).getText();
        Log.info("Error message: " + message);
        return message;
    }
}
