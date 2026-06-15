package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import capabilities.AndroidCaps;
import capabilities.IOSCaps;

import java.net.URL;

public class DriverFactory {
    public static AppiumDriver driver;

    public static void initDriver(String platform) throws Exception {
        if(platform.equalsIgnoreCase("android")) {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), AndroidCaps.getCaps());
        } else {
            driver = new IOSDriver(new URL("http://127.0.0.1:4723"), IOSCaps.getCaps());
        }
    }

    public static AppiumDriver getDriver() {
        return driver;
    }
}
