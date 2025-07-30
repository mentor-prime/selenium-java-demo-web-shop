package Project_Pages;

import Project_Drivers.DriverManager;
import Project_Locators.ShoppingCartLocators;
import org.openqa.selenium.WebDriver;

public class ShoppingCartPage {
    WebDriver driver = DriverManager.getDriver();

    public void clickRemoveCheckbox() {
        driver.findElement(ShoppingCartLocators.removeCheckBox).click();
    }

}
