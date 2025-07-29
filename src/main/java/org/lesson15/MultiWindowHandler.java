package org.lesson15;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.ArrayList;
import java.util.List;

public class MultiWindowHandler {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        String[] urls = {
                "http://www.automationpractice.pl/index.php",
                "https://zoo.waw.pl/",
                "https://www.w3schools.com/",
                "https://www.clickspeedtester.com/click-counter/",
                "https://andersenlab.com/"
        };

        List<String> windowHandles = new ArrayList<>();
        for (String url : urls) {
            driver.get(url);
            System.out.println("Title: " + driver.getTitle() + " | URL: " + driver.getCurrentUrl());
            windowHandles.add(driver.getWindowHandle());
        }

        for (String handle : windowHandles) {
            driver.switchTo().window(handle);
            if (driver.getTitle().contains("Zoo")) {
                driver.close();
                System.out.println("Closed Zoo page");
            }
        }

        driver.quit();
    }
}