package Project_Tests;

import Project_Base.BaseTest;
import Project_Drivers.DriverManager;
import Project_Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import Project_Pages.DashboardPage;

public class LoginPageTest extends BaseTest {
    DashboardPage dashboard =new DashboardPage();
    LoginPage loginPage =new LoginPage();
    WebDriver driver = DriverManager.getDriver();

    @Test(description = "TC_LOGIN_001 - Verify Login with valid credentials")
    public void TC_LOGIN_001_verifyLoginWithValidCredentials() {
        System.out.println(" Starting test: TC_LOGIN_002 - valid Credentails");
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();
        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("https://demowebshop.tricentis.com"),
                "User is not on the expected site after login!");
    }

    @Test(description = "TC_LOGIN_002 - Verify that login fails with an incorrect email.")
    public void TC_LOGIN_002_verifyLoginFailsWithInvalidEmail() {
        System.out.println(" Starting test: TC_LOGIN_002 - Invalid Email");
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("invalidcheck@gmail.com");
        dashboard.enterPassword("Tester@123");
        dashboard.clickLogin();

        // Get actual error message displayed on login page
        String actualError = loginPage.getLoginErrorMessage();

        // Log the full error message in the console
        System.out.println(actualError);
        //        Reporter.log( actualError, true);

        // Assert the key part of the error is present
        Assert.assertTrue(actualError.contains("No customer account found"), "Expected error for invalid email not found in the message!");

        // Ensure still on login page
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("/login")) {
            System.out.println(" User remained on login page as expected.");
        } else {
            System.out.println(" User was redirected from login page unexpectedly: " + currentUrl);
            Assert.fail("User was redirected from login page unexpectedly!");
        }
    }

    @Test(description = "TC_LOGIN_003 - Verify that login fails with an incorrect password.")
    public void TC_LOGIN_003_verifyLoginWithInvalidPassword() {
        System.out.println(" Starting test: TC_LOGIN_003 - Invalid Password");
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("autester78@gmail.com"); // Valid email
        dashboard.enterPassword("invalid"); // Invalid password
        dashboard.clickLogin();
        String actualError = loginPage.getLoginErrorMessage();
        // Log the message in console
        System.out.println(actualError);
//        Reporter.log( actualError, true);

        // Assert the error contains message about unsuccessful login or incorrect credentials
        Assert.assertTrue(actualError.contains("Login was unsuccessful"),
                "Expected error message for invalid password was not shown!");
    }

    @Test(description = "TC_LOGIN_004 - Verify that login fails if the email field is left empty.")
    public void TC_LOGIN_004_verifyLoginWithEmptyEmail() {
        System.out.println("Starting test: TC_LOGIN_004 - Empty Email");
        dashboard.navigateToLoginPage();
        dashboard.enterEmail(""); // Leave email empty
        dashboard.enterPassword("Tester@123"); // Valid password
        dashboard.clickLogin();

        String actualError = loginPage.getLoginErrorMessage();

        // Log the actual error
        System.out.println(actualError);
//        Reporter.log( actualError, true);

        // Assert the error message mentions login failure
        Assert.assertTrue(actualError.contains("Login was unsuccessful"),
                "Expected error message for empty email was not shown!");
    }

    @Test(description = "TC_LOGIN_005 - Verify that login fails if the password field is left empty.")
    public void TC_LOGIN_005_verifyLoginWithEmptyPassword() {
        System.out.println("Starting test: TC_LOGIN_005 - Empty Password");
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("tester15@t.com"); // Leave email empty
        dashboard.enterPassword(""); // empty password
        dashboard.clickLogin();

        String actualError = loginPage.getLoginErrorMessage();

        // Log the actual error
        System.out.println(actualError);
//        Reporter.log( actualError, true);

        // Assert the error message mentions login failure
        Assert.assertTrue(actualError.contains("Login was unsuccessful"),
                "Expected error message for empty email was not shown!");
    }


}
