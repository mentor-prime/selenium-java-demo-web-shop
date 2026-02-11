package Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginObjects {

    @FindBy(id = "Email")
    public WebElement field_emailAddress;

    @FindBy(id = "Password")
    public WebElement field_password;

    @FindBy(css = ".login-button")
    public WebElement button_login;

    // If you still need error messages, keep them here too (recommended)
    @FindBy(css = "span[for='Email']")
    public WebElement emailErrorMessage;

    @FindBy(css = "div.validation-summary-errors span")
    public WebElement loginErrorMessage;

    @FindBy(css = "div.validation-summary-errors ul li")
    public WebElement passwordErrorMessage;
}