package org.lesson15;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginAutomation {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.get("https://qa-course-01.andersenlab.com/login");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("aruzhanhik13@gmail.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("sasalele");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
        System.out.println("Login successful: " + driver.getCurrentUrl().contains("dashboard"));
        driver.quit();
    }
}