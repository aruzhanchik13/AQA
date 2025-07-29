package org.lesson15;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverSetup {
    public static void main(String[] args) {
    WebDriverManager.chromedriver().setup();  // Auto-downloads chromedriver
    ChromeOptions options = new ChromeOptions();
    options.setBinary("drivers/chrome-win64/chrome.exe");
    WebDriver driver = new ChromeDriver(options);
    driver.get("https://www.google.com/");
}
}
