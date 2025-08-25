package lesson21;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class AndroidPage {
    AppiumDriver driver;
    WebDriverWait wait;

    public AndroidPage(AppiumDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    private static final class Locators{
        private static final By view = AppiumBy.accessibilityId("Views");
        private static final By dateWidgets = AppiumBy.accessibilityId("Date Widgets");
        private static final By dialogOptions = AppiumBy.accessibilityId("1. Dialog");
        private static final By changeTheDate = AppiumBy.accessibilityId("change the date");
        private static final By changeTheTime = AppiumBy.accessibilityId("change the time(spinner)");
        private static final By nextMonth = AppiumBy.accessibilityId("Next month");
        private static final By okButton = AppiumBy.id("android:id/button1");
        private static final By hours = AppiumBy.xpath("(//*[@resource-id ='android:id/numberpicker_input'])[1]");
        private static final By minutes = AppiumBy.xpath("(//*[@resource-id ='android:id/numberpicker_input'])[2]");
        private static final By pm = AppiumBy.xpath("//android.widget.Button[@text=\"PM\"]");
        private static final By textSwitcher = AppiumBy.accessibilityId("TextSwitcher");
        private static final By nextButton = AppiumBy.accessibilityId("Next");
        private static final By allTextViews = AppiumBy.className("android.widget.TextView");
    }

    public void openDialogOptions(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.view)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.dateWidgets)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.dialogOptions)).click();
    }

    public void openDatePicker(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.changeTheDate)).click();
    }

    public void openTimeSpinner(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.changeTheTime)).click();
    }

    public void setTimePM(int hours, int minutes){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.pm)).click();
        WebElement hoursField = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.hours));
        hoursField.clear();
        hoursField.sendKeys(String.valueOf(hours));

        WebElement minutesField = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.minutes));
        minutesField.clear();
        minutesField.sendKeys(String.valueOf(minutes));
    }

    public void clickOk(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.okButton)).click();
    }

    public void selectTomorrowDate(){
        LocalDate todayDate = LocalDate.now();
        LocalDate tomorrow = todayDate.plusDays(1);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
        By tomorrowDate = AppiumBy.accessibilityId(tomorrow.format(formatter));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(tomorrowDate)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.okButton)).click();
        } catch (Exception e) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.nextMonth)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(tomorrowDate)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.okButton)).click();
        }
    }

    // Method to count elements in Views screen (42 navigation buttons)
    public int countElementsInViews(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.view)).click();

        // Wait for Views screen to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Find all clickable TextView elements (navigation buttons)
        List<WebElement> navigationElements = driver.findElements(
                By.xpath("//android.widget.TextView[@clickable='true']")
        );

        System.out.println("Found " + navigationElements.size() + " clickable TextView elements");

        // Print all found elements for debugging
        for (int i = 0; i < navigationElements.size(); i++) {
            WebElement element = navigationElements.get(i);
            System.out.println((i + 1) + ": " + element.getText() + " (clickable: " + element.getAttribute("clickable") + ")");
        }

        return navigationElements.size();
    }

    // Method to test TextSwitcher Next button functionality
    public String testNextButtonFunctionality(int numberOfPresses) {
        // Navigate to Views → TextSwitcher
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.view)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.textSwitcher)).click();

        // Wait for TextSwitcher screen to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Find the Next button
        WebElement nextButton = wait.until(ExpectedConditions.visibilityOfElementLocated(Locators.nextButton));

        // Find the counter display (second TextView element)
        List<WebElement> textViews = driver.findElements(Locators.allTextViews);
        WebElement counterDisplay = null;

        if (textViews.size() >= 2) {
            counterDisplay = textViews.get(1); // Second element (index 1)
            System.out.println("Counter display text: " + counterDisplay.getText());
        } else {
            System.out.println("Not enough TextView elements found. Total: " + textViews.size());
            // Try alternative approach if needed
            counterDisplay = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(//android.widget.TextView)[2]")));
        }

        String initialText = counterDisplay.getText();
        System.out.println("Initial counter text: " + initialText);

        // Press the Next button specified number of times
        for (int i = 0; i < numberOfPresses; i++) {
            nextButton.click();
            // Small delay between clicks to allow animation
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Update the counter display reference after each click
            textViews = driver.findElements(Locators.allTextViews);
            if (textViews.size() >= 2) {
                counterDisplay = textViews.get(1);
                System.out.println("After press " + (i + 1) + ": " + counterDisplay.getText());
            }
        }

        // Get the final text
        String finalText = counterDisplay.getText();
        System.out.println("Final counter text after " + numberOfPresses + " presses: " + finalText);

        return finalText;
    }

    // Method to navigate back
    public void navigateBack() {
        driver.navigate().back();
    }
}
