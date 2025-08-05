package Pages;

import Drivers.DriverManager;
import Locators.PdpLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.List;

public class PdpPage {

    WebDriver driver = DriverManager.getDriver();

    public void productDetailsVisible() {
        Assert.assertTrue(driver.findElement(PdpLocators.productDetails).isDisplayed());
    }

    public void enterQuantity(String quantity) {
        WebElement qtyInput = driver.findElement(PdpLocators.itemQuantity);
        qtyInput.clear();
        qtyInput.sendKeys(quantity);
    }

    public void updateShoppingCartButton() {
        driver.findElement(PdpLocators.updateShoppingCartBtn).click();
    }

    public String getTotalPrice() {
        return driver.findElement(PdpLocators.totalPrice).getText();
    }

    public void getProductReviews() {
        List<WebElement> reviews = driver.findElements(PdpLocators.productReviews);
        for (WebElement review : reviews) {
            System.out.println("Review: " + review.getText());
        }
    }

    public void productPriceVisible() {
        Assert.assertTrue(driver.findElement(PdpLocators.productPrices).isDisplayed());
    }

    public void clickproduct(){
        driver.findElement(PdpLocators.productName).click();
    }
}
