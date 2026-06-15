package pages;

import io.appium.java_client.pagefactory.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.AppiumDriver;

import java.time.Duration;

public class LoginPage {

    AppiumDriver driver;

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(id="username")
    @iOSXCUITFindBy(accessibility="username")
    private WebElement username;

    @AndroidFindBy(id="password")
    @iOSXCUITFindBy(accessibility="password")
    private WebElement password;

    @AndroidFindBy(id="loginBtn")
    @iOSXCUITFindBy(accessibility="loginBtn")
    private WebElement loginBtn;

    public void login(String u, String p){
        username.sendKeys(u);
        password.sendKeys(p);
        loginBtn.click();
    }
}
