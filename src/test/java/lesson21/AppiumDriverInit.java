package lesson21;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumDriverInit {
    AppiumDriver driver;

    public AppiumDriver getDriver() {
        try {
            driver = initDriver();
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        return driver;
    }
    private AppiumDriver initDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setPlatformName("Android");
        options.setPlatformVersion("15.0");
        options.setAutomationName("UiAutomator2");
        options.setAppActivity("io.appium.android.apis.ApiDemos");
        options.setAppPackage("io.appium.android.apis");
        driver = new AppiumDriver(new URL("http://192.168.0.108:4723"), options);
        return driver;
    }


}