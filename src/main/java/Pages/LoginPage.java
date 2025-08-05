package Pages; // IMPORTANT: Ensure this package name matches your setup (e.g., Pages)

import Drivers.DriverManager;
import Locators.LoginLocators;
import org.openqa.selenium.WebDriver;


public class LoginPage {
    WebDriver driver = DriverManager.getDriver();

    public String getEmailErrorMessage() {
        return driver.findElement(LoginLocators.emailErrorMessage).getText().trim();
    }

    public String getPasswordErrorMessage() {
        return driver.findElement(LoginLocators.passwordErrorMessage).getText().trim();
    }

    public String getLoginErrorMessage() {
        return driver.findElement(LoginLocators.loginErrorMessage).getText().trim();
    }

}
