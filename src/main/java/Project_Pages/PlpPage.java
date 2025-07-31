package Project_Pages;

import Project_Drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PlpPage {

    WebDriver driver = DriverManager.getDriver();

    public void clickOnCategory(String categoryName) {
        driver.findElement(By.xpath("//div[@class='block block-category-navigation']//a[normalize-space(text())='" + categoryName + "']")).click();
    }

}
