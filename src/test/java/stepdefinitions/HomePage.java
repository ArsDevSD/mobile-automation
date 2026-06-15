package pages;

import io.appium.java_client.pagefactory.*;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class HomePage {

    AppiumDriver driver;

    public HomePage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
                this
        );
    }

    @AndroidFindBy(id = "welcomeText")
    @iOSXCUITFindBy(accessibility = "welcomeText")
    private WebElement welcomeText;

    public boolean isHomeDisplayed() {
        return welcomeText.isDisplayed();
    }
}