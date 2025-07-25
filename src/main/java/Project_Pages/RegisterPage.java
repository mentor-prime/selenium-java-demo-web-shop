package Project_Pages;

import Project_Drivers.DriverManager;
import Project_Locators.RegisterLocators;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    WebDriver driver = DriverManager.getDriver();

    public void navigateToRegisterPage() {
        DriverManager.getDriver().get("https://demowebshop.tricentis.com/register");
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("male")) {
            driver.findElement(RegisterLocators.genderMale).click();
        } else if (gender.equalsIgnoreCase("female")) {
            driver.findElement(RegisterLocators.genderFemale).click();
        }
    }

    public void enterFirstName(String fname) {
        driver.findElement(RegisterLocators.firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(RegisterLocators.lastName).sendKeys(lname);
    }

    public void enterEmail(String email) {
        driver.findElement(RegisterLocators.email).sendKeys(email);
    }

    public void enterPassword(String password) {
        driver.findElement(RegisterLocators.password).sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        driver.findElement(RegisterLocators.confirmPassword).sendKeys(confirmPassword);
    }

    public void clickRegisterButton() {
        driver.findElement(RegisterLocators.registerButton).click();
    }

    public String getSuccessMessage() {
        return driver.findElement(RegisterLocators.registerationSuccessMessage).getText();
    }

    public String getFirstNameError() {
        return driver.findElement(RegisterLocators.firstNameError).getText();
    }

    public String getLastNameError() {
        return driver.findElement(RegisterLocators.lastNameError).getText();
    }

    public String getEmailError() {
        return driver.findElement(RegisterLocators.emailError).getText();
    }

    public String getExistingEmailError() {
        return driver.findElement(RegisterLocators.emailExistError).getText();
    }

    public String getPasswordError() {
        return driver.findElement(RegisterLocators.passwordError).getText();
    }

    public String getConfirmPasswordError() {
        return driver.findElement(RegisterLocators.confirmPasswordError).getText();
    }
}
