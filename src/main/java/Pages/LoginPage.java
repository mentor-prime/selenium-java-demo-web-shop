package Pages;

import Locators.LoginObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {

    private final WebDriver driver;
    private final LoginObjects login;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.login = new LoginObjects();
        PageFactory.initElements(driver, this.login);
    }

    public String getEmailErrorMessage() {
        return login.emailErrorMessage.getText().trim();
    }

    public String getPasswordErrorMessage() {
        return login.passwordErrorMessage.getText().trim();
    }

    public String getLoginErrorMessage() {
        return login.loginErrorMessage.getText().trim();
    }

    public void verifyEmailFieldIsDisplayed() {
        Assert.assertTrue(login.field_emailAddress.isDisplayed(), "Email field is not displayed");
    }

    public void verifyPasswordFieldIsDisplayed() {
        Assert.assertTrue(login.field_password.isDisplayed());
    }

    public void verifyLoginButtonIsDisplayed() {
        Assert.assertTrue(login.button_login.isDisplayed());
    }

    // Optional helpful methods (recommended)
    public void enterEmail(String email) {
        login.field_emailAddress.clear();
        login.field_emailAddress.sendKeys(email);
    }

    public void enterPassword(String password) {
        login.field_password.clear();
        login.field_password.sendKeys(password);
    }

    public void clickLogin() {
        login.button_login.click();
    }
}