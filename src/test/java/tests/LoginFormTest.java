package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import core.logsetup.Log;
import pages.LoginPage;

public class LoginFormTest extends BaseTest {

    @Test
    public void loginFormValidationTest() {
        LoginPage loginPage = new LoginPage();

        // Using a standard internet test login page
        loginPage.gotoUrl("https://the-internet.herokuapp.com/login")
                .enterUsername("tomsmith")
                .enterPassword("SuperSecretPassword!")
                .clickLogin();

        String message = loginPage.getSuccessMessage();
        Assert.assertTrue(message.contains("You logged into a secure area!"));
        Log.info("Completed test for Login Form validation.");
    }
}
