package stepdefinitions;

import base.DriverFactory;
import io.cucumber.java.en.*;
import pages.LoginPage;
import pages.HomePage;
import utils.AssertionUtils;
import utils.JsonUtils;
import models.LoginData;

public class LoginSteps {

    LoginPage login;
    HomePage home;

    LoginData loginData;

    @Given("user is on login page")
    public void loginPage() {

        login = new LoginPage(DriverFactory.getDriver());

        // read JSON file
        loginData = JsonUtils.readJson(
                "src/test/resources/login.json",
                LoginData.class
        );
    }

    @When("user enters valid credentials")
    public void validLogin() {

        login.login(loginData.getUsername(), loginData.getPassword());
    }

    @Then("user should see home page")
    public void verifyHome() {

        home = new HomePage(DriverFactory.getDriver());
        AssertionUtils.verifyTrue(home.isHomeDisplayed(), "Home not displayed");
    }
}