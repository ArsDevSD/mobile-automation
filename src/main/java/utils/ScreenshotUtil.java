package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String capture(AppiumDriver driver, String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String path = "target/screenshots/" + name + ".png";
            Files.copy(src.toPath(), new File(path).toPath());
            return path;
        } catch (Exception e) {
            return null;
        }
    }
}