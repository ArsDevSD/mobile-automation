package capabilities;

import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.URL;
import io.appium.java_client.AppiumDriver;

public class BrowserStackCaps {

    public static AppiumDriver getDriver(String platform) throws Exception {

        DesiredCapabilities caps = new DesiredCapabilities();

        caps.setCapability("browserstack.user", "YOUR_USER");
        caps.setCapability("browserstack.key", "YOUR_KEY");

        caps.setCapability("app", "bs://xxxxx");

        return new AppiumDriver(
                new URL("http://hub.browserstack.com/wd/hub"),
                caps
        );
    }
}