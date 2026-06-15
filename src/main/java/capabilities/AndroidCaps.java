package capabilities;

import io.appium.java_client.android.options.UiAutomator2Options;

public class AndroidCaps {
    public static UiAutomator2Options getCaps() {
        return new UiAutomator2Options()
                .setDeviceName("Android Emulator")
                .setAppPackage("com.demo")
                .setAppActivity("MainActivity");
    }
}
