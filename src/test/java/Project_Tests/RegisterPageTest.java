package Project_Tests;
import Project_Base.BaseTest;
import Project_Pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterPageTest extends BaseTest {

    RegisterPage registerPage = new RegisterPage();

    @Test(description = "TC_REGISTER_001 - Verify that a new user can register with valid details.")
    public void TC_REGISTER_001_verifyValidRegistration() {
        System.out.println("Navigating to Registration Page...");
        registerPage.navigateToRegisterPage();
        System.out.println("Filling registration form with valid data...");
        registerPage.selectGender("male");
        registerPage.enterFirstName("danyal");
        registerPage.enterLastName("tester");
        registerPage.enterEmail("danyaltester8445@gmail.com");
        registerPage.enterPassword("123456");
        registerPage.enterConfirmPassword("123456");

        System.out.println("Submitting the registration form...");
        registerPage.clickRegisterButton();

        System.out.println("Verifying success message...");
        Assert.assertTrue(registerPage.getSuccessMessage().contains("Your registration completed"),
                "Expected registration success message not found!");
    }

    @Test(description = "TC_REGISTER_002 - Verify that registration fails if required fields are left empty.")
    public void TC_REGISTER_002_verifyRegistrationWithEmptyFields() {
        System.out.println("Navigating to Registration Page...");
        registerPage.navigateToRegisterPage();
        registerPage.selectGender("Male");  // Assuming this method handles male selection

        registerPage.clickRegisterButton(); // Click without filling other fields

        // Now assert that all required field errors are shown
        Assert.assertTrue(registerPage.getFirstNameError().contains("First name is required."));
        Assert.assertTrue(registerPage.getLastNameError().contains("Last name is required."));
        Assert.assertTrue(registerPage.getEmailError().contains("Email is required."));
        Assert.assertTrue(registerPage.getPasswordError().contains("Password is required."));
        Assert.assertTrue(registerPage.getConfirmPasswordError().contains("Password is required."));
    }

    @Test(description = "TC_REGISTER_003 - Verify that registration fails if passwords do not match.")
    public void TC_REGISTER_003_verifyRegistrationWithMismatchedPasswords() {
        System.out.println("Navigating to Registration Page...");
        registerPage.navigateToRegisterPage();
        registerPage.selectGender("Male");
        registerPage.enterFirstName("danyal");
        registerPage.enterLastName("tester");
        registerPage.enterEmail("danyaltester@gmail.com");
        registerPage.enterPassword("tester12345");
        registerPage.enterConfirmPassword("Password125");//password are mismatched
        registerPage.clickRegisterButton();

        String errorMsg = registerPage.getConfirmPasswordError();  // This should point to the specific password mismatch error
        // Log the actual error message to console
        System.out.println("Password : " + errorMsg);
        Assert.assertTrue(errorMsg.contains("The password and confirmation password do not match."));
    }

    @Test(description = "TC_REGISTER_004 - Verify that registration fails if the email format is invalid.")
    public void TC_REGISTER_004_verifyRegistrationWithInvalidEmailFormat() {
        System.out.println("Navigating to Registration Page...");
        registerPage.navigateToRegisterPage();
        registerPage.selectGender("Male");
        registerPage.enterFirstName("danyal");
        registerPage.enterLastName("tester");
        registerPage.enterEmail("danyaltester@"); // Invalid email format
        registerPage.enterPassword("tester12345");
        registerPage.enterConfirmPassword("tester12345");
        registerPage.clickRegisterButton();

        // Get the error message shown for invalid email
        String emailFormatError = registerPage.getEmailError();

        // Log the actual error message to console
        System.out.println("error message: " + emailFormatError);

        // Assertion to check if the error message is correct
        Assert.assertTrue(emailFormatError.contains("Wrong email"),
                "Expected error message for invalid email format not displayed!");
    }

    @Test(description = "TC_REGISTER_005 - Verify that registration fails if the email is already in use.")
    public void TC_REGISTER_005_verifyRegistrationWithExistingEmail() {
        System.out.println("Navigating to Registration Page...");
        registerPage.navigateToRegisterPage();
        registerPage.selectGender("Male");
        registerPage.enterFirstName("danyal");
        registerPage.enterLastName("tester");
        registerPage.enterEmail("danyaltester@gmail.com"); // Already registered email
        registerPage.enterPassword("tester12345");
        registerPage.enterConfirmPassword("tester12345");
        registerPage.clickRegisterButton();

        // Get the error message for already existing email
        String existingEmailError = registerPage.getExistingEmailError();

        // Log the message in console
        System.out.println(" error message: " + existingEmailError);

        // Assert the expected error is displayed
        Assert.assertTrue(existingEmailError.contains("The specified email already exists"),
                "Expected error message for existing email not displayed!");
    }
}
