package capabilities;

import io.appium.java_client.ios.options.XCUITestOptions;

public class IOSCaps {
    public static XCUITestOptions getCaps() {
        return new XCUITestOptions()
                .setDeviceName("iPhone 15")
                .setPlatformVersion("17.0")
                .setBundleId("com.demo");
    }
}
