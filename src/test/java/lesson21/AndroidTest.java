package lesson21;

import io.appium.java_client.AppiumDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AndroidTest {
    AppiumDriver driver;
    AndroidPage androidPage;

    @BeforeMethod
    public void setUp(){
        driver = new AppiumDriverInit().getDriver();
        androidPage = new AndroidPage(driver);
    }

    @AfterMethod
    public void close(){
        driver.quit();
    }

    @Test
    public void setDateAndTimeTest(){
        androidPage.openDialogOptions();
        androidPage.openDatePicker();
        androidPage.selectTomorrowDate();
        androidPage.openTimeSpinner();
        androidPage.setTimePM(11,11);
        try{
            Thread.sleep(3000);
        } catch (InterruptedException ignored) {
        }
        androidPage.clickOk();
    }

    @Test
    public void testNumberOfElementsInViews() {
        int elementCount = androidPage.countElementsInViews();
        System.out.println("Found " + elementCount + " navigation elements");
        Assert.assertEquals(elementCount, 42, "Expected 42 navigation elements, but found " + elementCount);

        // Navigate back to main screen for next tests
        androidPage.navigateBack();
    }

    @Test
    public void testTextSwitcherNextButton() {
        int numberOfPresses = 5;
        String finalText = androidPage.testNextButtonFunctionality(numberOfPresses);

        // Verify the counter shows the correct number
        try {
            int finalCount = Integer.parseInt(finalText);
            // The counter might start from 0 or 1, so we check both possibilities
            Assert.assertTrue(finalCount == numberOfPresses || finalCount == numberOfPresses + 1,
                    "Expected counter to show " + numberOfPresses + " or " + (numberOfPresses + 1) +
                            " after " + numberOfPresses + " presses, but got: " + finalCount);
        } catch (NumberFormatException e) {
            Assert.fail("Counter text is not a number: " + finalText);
        }

        // Navigate back to main screen
        androidPage.navigateBack();
        androidPage.navigateBack();
    }

    @Test
    public void testTextSwitcherWithDifferentPressCounts() {
        // Navigate to main screen first
        for (int i = 0; i < 3; i++) {
            androidPage.navigateBack();
        }

        int[] testCases = {3, 7, 2};

        for (int presses : testCases) {
            System.out.println("Testing with " + presses + " presses...");
            String finalText = androidPage.testNextButtonFunctionality(presses);

            try {
                int finalCount = Integer.parseInt(finalText);
                Assert.assertTrue(finalCount == presses || finalCount == presses + 1,
                        "After " + presses + " presses, expected counter to show " + presses +
                                " or " + (presses + 1) + ", but got: " + finalCount);
            } catch (NumberFormatException e) {
                Assert.fail("Counter text is not a number: " + finalText);
            }

            // Navigate back to main screen for next test
            for (int i = 0; i < 2; i++) {
                androidPage.navigateBack();
            }
        }
    }
}