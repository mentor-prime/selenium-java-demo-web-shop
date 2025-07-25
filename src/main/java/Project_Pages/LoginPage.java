package Project_Pages; // IMPORTANT: Ensure this package name matches your setup (e.g., Project_Pages)

import Project_Base.BaseTest;
import Project_Drivers.DriverManager;
import Project_Locators.LoginLocators;
import Project_Utils.CommonActions; // IMPORTANT: Ensure this import matches your CommonActions' package
import org.openqa.selenium.By;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;


public class LoginPage {
    WebDriver driver = DriverManager.getDriver();

    public String getLoginErrorMessage() {
        return driver.findElement(LoginLocators.loginErrorMessage).getText().trim();
    }



}
