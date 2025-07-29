package org.lesson15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.nio.file.Path;
import java.nio.file.Paths;

public class AvatarUpdater {
    public static void main(String[] args) throws InterruptedException {
        // Auto-download and setup chromedriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        // Login first
        driver.get("https://qa-course-01.andersenlab.com/login");
        driver.findElement(By.xpath("//input[@name='email']")).sendKeys("aruzhanhik13@gmail.com");
        driver.findElement(By.xpath("//input[@name='password']")).sendKeys("sasalele");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);



        // Upload avatar
        WebElement avatar = driver.findElement(By.xpath("//img[contains(@src,'upload_photo')]"));
        avatar.click();

        Path filePath = Paths.get("src/test/resources/avatar.jpg");
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys(filePath.toAbsolutePath().toString());
        driver.findElement(By.xpath("//button[text()='Save']")).click();

        System.out.println("Avatar updated successfully!");
        driver.quit();
    }
    }
