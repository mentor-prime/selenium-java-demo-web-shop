package Tests;

import Base.BaseTest;
import Pages.CheckoutPage;
import Pages.DashboardPage;
import Pages.PdpPage;
import Pages.SearchPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Pdp extends BaseTest {

    DashboardPage dashboard = new DashboardPage();
    PdpPage pdp = new PdpPage();
    CheckoutPage checkout = new CheckoutPage();
    SearchPage searchPage = new SearchPage();


    @BeforeMethod
    public void LoginDetails() {
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();
    }

    @Test(description = "TC_PDP_001 - Verify that product details are displayed correctly")
    public void TC_PDP_001_verifyProductDetailsVisible() throws InterruptedException {
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        pdp.clickproduct();
        pdp.productDetailsVisible();
    }

    @Test(description = "TC_PDP_002 - Verify that product can be added to the cart")
    public void TC_PDP_002_verifyAddToCartFunctionality() throws InterruptedException {
        // Add product to cart
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        System.out.println("product Added to Cart");
    }

    @Test(description = "TC_PDP_003 - Verify Quantity Update in Cart")
    public void TC_PDP_003_verifyQuantityUpdate() throws InterruptedException {
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        // Go to Cart
        checkout.goToCart();
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"));
        pdp.enterQuantity("5"); // max 5 allowed
        pdp.updateShoppingCartButton();
        pdp.getTotalPrice();
    }

    @Test(description = "TC_PDP_004 - Verify that product reviews are visible")
    public void TC_PDP_004_verifyProductReviews() throws InterruptedException {
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        pdp.clickproduct();
        pdp.getProductReviews();
    }

    @Test(description = "TC_PDP_005 - Verify that price tags are displayed correctly")
    public void TC_PDP_005_verifyPriceTagsVisible() {
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        pdp.clickproduct();
        pdp.productPriceVisible();
    }
}
