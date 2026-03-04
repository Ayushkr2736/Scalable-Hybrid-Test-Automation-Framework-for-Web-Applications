package pages;

import core.driver.DriverManager;
import core.logsetup.Log;
import pages.pageelements.LoginPageElements;

public class LoginPage {

    public LoginPageElements elements() {
        return new LoginPageElements();
    }

    public LoginPage gotoUrl(String url) {
        DriverManager.getDriver().goToUrl(url);
        Log.info("Navigated to Login URL.");
        return this;
    }

    public LoginPage enterUsername(String username) {
        DriverManager.getDriver().findElement(elements().getUsernameField()).typeText(username);
        Log.info("Entered username: " + username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        DriverManager.getDriver().findElement(elements().getPasswordField()).typeText(password);
        Log.info("Entered password: " + password);
        return this;
    }

    public LoginPage clickLogin() {
        DriverManager.getDriver().findElement(elements().getLoginButton()).click();
        Log.info("Clicked login button");
        return this;
    }

    public String getSuccessMessage() {
        return DriverManager.getDriver().findElement(elements().getSuccessMessage()).getText();
    }
}
