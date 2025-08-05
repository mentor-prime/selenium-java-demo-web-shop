package Pages;

import Drivers.DriverManager;
import Locators.ShoppingCartLocators;
import org.openqa.selenium.WebDriver;

public class ShoppingCartPage {
    WebDriver driver = DriverManager.getDriver();

    public void clickRemoveCheckbox() {
        driver.findElement(ShoppingCartLocators.removeCheckBox).click();
    }

}
