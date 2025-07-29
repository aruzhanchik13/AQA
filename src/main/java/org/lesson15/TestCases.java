package org.lesson15;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCases {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://qa-course-01.andersenlab.com/registration");

         // Test Case 1: Empty First Name. you can comment out based on what testcase to test

         WebElement firstName = driver.findElement(By.name("firstName"));
        firstName.sendKeys(""); // Empty first name

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        boolean isErrorDisplayed = driver.findElement(By.xpath("//div[contains(text(),'First Name is required')]"))
                .isDisplayed();
        System.out.println("Test Case 1: " + (isErrorDisplayed ? "Passed" : "Failed"));

        // Test Case 2: Invalid Email
        WebElement email = driver.findElement(By.name("email"));
        email.sendKeys("invalid@"); // Invalid email format

        driver.findElement(By.xpath("//button[@type='submit']")).click();

        boolean isErrorDisplayed2 = driver.findElement(By.xpath("//div[contains(text(),'Invalid email')]"))
                .isDisplayed();
        System.out.println("Test Case 2: " + (isErrorDisplayed ? "Passed" : "Failed"));

        driver.quit();
    }
}