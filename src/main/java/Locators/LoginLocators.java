package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginLocators {

    public static By emailErrorMessage = By.cssSelector("span[for='Email']");
    public static By loginErrorMessage = By.cssSelector("div[class='validation-summary-errors'] span");
    public static  By passwordErrorMessage = By.cssSelector("div[class='validation-summary-errors'] ul li");


    @FindBy(id = "Email")
    public static WebElement field_emailAddress;

    @FindBy(id = "Password")
    public WebElement field_password;

    @FindBy(css = ".login-button")
    public WebElement button_login;

}
