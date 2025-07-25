package Project_Locators;

import Project_Drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchLocators {

    public static By searchBarField = By.cssSelector("#small-searchterms");
    public static By searchButton = By.cssSelector("input[value='Search']");

}
