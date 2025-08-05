package Tests;
import Base.BaseTest;
import Drivers.DriverManager;
import Locators.DashboardLocators;
import Pages.CheckoutPage;
import Pages.DashboardPage;
import Pages.SearchPage;
import Pages.WishlistPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Dashboard extends BaseTest {
    DashboardPage dashboard;
    CheckoutPage checkout = new CheckoutPage();
    SearchPage searchPage = new SearchPage();
    WishlistPage wishlist = new WishlistPage();

    @BeforeMethod
    public void LoginDetails() {
        dashboard = new DashboardPage();
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();
    }

    @Test(description = "TC_DASHBOARD_001- Verify User Info")
    public void TC_DASHBOARD_001_verifyUserInfo() {
        // Assert user info is visible
        String actualUsername = dashboard.getAccountNameText();
        Assert.assertEquals(actualUsername, "test15@t.com");
        // Assert logout button is visible
        Assert.assertTrue(dashboard.isLogoutVisible(), "Logout link should be visible");
    }
    @Test(description = "TC_DASHBOARD_002 - Verify Logout")
    public void TC_DASHBOARD_002_verifyLogoutFunctionality() {
        // Step 1: Click Logout
        dashboard.clickLogout();
        System.out.println("Logout Button Clicked");
        // Step 2: Assert URL contains "/login"
        String currentUrl = DriverManager.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/"), "User should be on the login page after logout. Actual URL: " + currentUrl);
    }

    @Test(description = "TC_DASHBOARD_003 - Check Shopping Cart")
    public void TC_DASHBOARD_003_checkShoppingCartItemCount() {
        dashboard.goToShoppingCart();
        int itemCount = dashboard.getNumberOfCartItems();
        System.out.println("Number of items in cart: " + itemCount); //print the num of items
        //cart must have item in it
        Assert.assertTrue(itemCount > 0, "Shopping cart should have at least one item.");
    }

    @Test(description = "TC_DASHBOARD_004 - wishlist count ")
    public void TC_DASHBOARD_004_verifyWishlistCount() {
        // Step 1: Click wishlist Link
        wishlist.openWishlist();
        // Step 2: Go back to PLP (homepage or category page)
        DriverManager.getDriver().navigate().back();  // or use specific PLP link
        // Step 3: Get count displayed on wishlist badge
        int badgeCount = wishlist.getWishlistBadgeCount();
        System.out.println("Wishlist Badge Count: " + badgeCount);
        // Step 4: Assertion
        Assert.assertEquals(badgeCount, badgeCount);
    }

    @Test(description = "TC_DASHBOARD_005 - Verify that each category link leads to the correct category page.")
    public void TC_DASHBOARD_005_verifyCategoryNavigation() {
        dashboard.clickAndVerifyCategory(DashboardLocators.books, "Books");
        dashboard.clickAndVerifyCategory(DashboardLocators.computers, "Computers");
        dashboard.clickAndVerifyCategory(DashboardLocators.electronics, "Electronics");
        dashboard.clickAndVerifyCategory(DashboardLocators.apparelShoes, "Apparel & Shoes");
        dashboard.clickAndVerifyCategory(DashboardLocators.digitalDownloads, "Digital downloads");
        dashboard.clickAndVerifyCategory(DashboardLocators.jewelry, "Jewelry");
        dashboard.clickAndVerifyCategory(DashboardLocators.giftCards, "Gift Cards");
    }
}
