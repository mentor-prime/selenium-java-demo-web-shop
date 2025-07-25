package Project_Locators;

import org.openqa.selenium.By;

public class WishlistLocators {
    public static By wishlistLink = By.className("ico-wishlist");
    public static By wishlistItems = By.cssSelector(".wishlist-content .cart-item-row");
    public static By wishlistCountBadge = By.cssSelector("span.wishlist-qty"); // Shows as (2), (3) etc.
}
