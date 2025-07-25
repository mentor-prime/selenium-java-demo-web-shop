package Project_Pages;

import Project_Locators.WishlistLocators;
import Project_Drivers.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WishlistPage {

    public void openWishlist() {
        DriverManager.getDriver().findElement(WishlistLocators.wishlistLink).click();
    }

    public int getWishlistItemsCount() {
        List<WebElement> items = DriverManager.getDriver().findElements(WishlistLocators.wishlistItems);
        return items.size();
    }

    public int getWishlistBadgeCount() {
        String text = DriverManager.getDriver().findElement(WishlistLocators.wishlistCountBadge).getText(); // e.g., "(2)"
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }
}
