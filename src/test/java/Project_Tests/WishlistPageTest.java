package Project_Tests;

import Project_Drivers.DriverManager;
import Project_Locators.WishlistLocators;
import Project_Pages.DashboardPage;
import Project_Pages.WishlistPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WishlistPageTest {

    DashboardPage dashboard = new DashboardPage();
    WishlistPage wishlist = new WishlistPage();
    WebDriver driver = DriverManager.getDriver();


    @BeforeMethod
    public void LoginDetails() {
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();

    }
    @Test(description = "TC_WISHLIST_001 - Verify WishList Hyperlink")
    public void TC_WISHLIST_001_WishlistLinkNavigation() {
        wishlist.wishListLink();
    }

    @Test(description = "TC_WISHLIST_002 - Remove an item from Wishlist")
    public void TC_WISHLIST_002_RemoveItemFromWishlist() {
        wishlist.addtoWishListItem();
        wishlist.wishListLink();
        wishlist.removeItemWishlist();
    }

    @Test(description = "TC_WISHLIST_003 - Add item to Cart Button")
    public void TC_WISHLIST_003_RemoveItemFlow() {
        wishlist.addtoWishListItem();
        wishlist.wishListLink();
        //assertion to verify the product is present here or not
        wishlist.verifyItemIsVisibleInWishlist();
    }

    @Test(description = "TC_WISHLIST_004 - Share item(s) in Wishlist via Email  ")
    public void TC_WISHLIST_004_ShareWishlistViaEmail() {
        wishlist.addtoWishListItem();
        wishlist.friendWishlistEmail();
        Assert.assertTrue(driver.findElement(WishlistLocators.wishlistMessage).isDisplayed());
    }

    @Test(description = "TC_WISHLIST_005 - View item(s) using the Wishlist link")
    public void TC_WISHLIST_005_ViewWishlistItems() {
        wishlist.wishListLink();
        //assertion to verify the product is present here or not
        wishlist.verifyItemIsVisibleInWishlist();
    }
}
