package Project_Pages;
import Project_Locators.DashboardLocators;
import Project_Drivers.DriverManager;
import Project_Utils.CommonActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static Project_Drivers.DriverManager.logger;

public class DashboardPage {

    WebDriver driver = DriverManager.getDriver();

    public void navigateToLoginPage() {
        DriverManager.getDriver().get("https://demowebshop.tricentis.com/login");
    }

    public void enterEmail(String email) {
        WebElement emailField = driver.findElement(DashboardLocators.emailField);
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement passwordField = driver.findElement(DashboardLocators.passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(DashboardLocators.LoginBtn).click();
    }

    public String getAccountNameText() {
        return driver.findElement(DashboardLocators.accountName).getText();
    }

    public boolean isLogoutVisible() {
        return driver.findElement(DashboardLocators.logoutLink).isDisplayed();
    }
    public void clickLogout() {
        logger.info("Clicking on Logout link.");
        CommonActions.clickElement(DashboardLocators.logoutLink);
    }

    public boolean isOnLoginPage() {
        logger.info("Verifying if redirected to Login page after logout.");
        return CommonActions.isElementDisplayed(DashboardLocators.LoginBtn);
    }

    public void goToShoppingCart() {
        CommonActions.clickElement(DashboardLocators.cartLink);
    }

    public int getNumberOfCartItems() {
        String qtyText = CommonActions.getElementText(DashboardLocators.cartQuantityText); // e.g., "(1)"
        return Integer.parseInt(qtyText.replaceAll("[^0-9]", ""));
    }

    public void clickAndVerifyCategory(By categoryLocator, String categoryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            // Wait until the category is clickable
            System.out.println("Waiting for category: " + categoryName + " to be clickable.");
            WebElement categoryElement = wait.until(ExpectedConditions.elementToBeClickable(categoryLocator));

            // Click the category
            System.out.println("Clicking category: " + categoryName);
            categoryElement.click();

            // Wait for some element to ensure page load (e.g., heading or any content)
            wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("h1")));

        } catch (Exception e) {
            System.out.println("Error while clicking category: " + categoryName);
            e.printStackTrace();
        }

        // Navigate back
        System.out.println("Navigating back to homepage.");
        driver.navigate().back();

        // Wait for homepage logo or top menu to confirm page is ready for next click
        try {
            System.out.println("Waiting for homepage to reload before next action.");
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".header-logo")));
        } catch (Exception e) {
            System.out.println("Homepage did not load properly.");
            e.printStackTrace();
        }
    }

}



