package Project_Tests;

import Project_Pages.CheckoutPage;
import Project_Pages.DashboardPage;
import Project_Pages.SearchPage;
import Project_Pages.ShoppingCartPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShoppingCartPageTest {


    DashboardPage dashboard = new DashboardPage();
    CheckoutPage checkout = new CheckoutPage();
    SearchPage searchPage = new SearchPage();
    ShoppingCartPage shopping  = new ShoppingCartPage();

    @BeforeMethod
    public void LoginDetails() {
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();

}
    @Test(description = "TC_ShoppingCart_001 - Verify user is able to checkout after ticking the terms of service checkbox")
    public void TC_ShoppingCart_001_checkoutAfterAcceptingTerms() throws InterruptedException {
        // Navigate to Cart
        checkout.goToCart();
        Thread.sleep(2000); // Optional wait if needed for cart to load
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"));
        // Verify cart is empty
        Assert.assertTrue(checkout.isCartEmptyMessageDisplayed("Your Shopping Cart is empty!"));
    }

    @Test(description = "TC_ShoppingCart_002 - Verify navigation from cart to checkout page")
    public void TC_ShoppingCart_002_verifyNavigationFromCartToCheckout() throws InterruptedException {
        // Add product to cart
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        Thread.sleep(3000);
        // Navigate to cart
        checkout.goToCart();
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"), "Shopping cart page is not loaded.");
        // Accept terms and proceed to checkout
        checkout.acceptTermsAndConditions();
        checkout.proceedToCheckout();
        // Assert checkout page is loaded
        Assert.assertTrue(checkout.isConfirmOrderVisible(), "Checkout page did not load successfully.");
    }

    @Test(description = "TC_ShoppingCart_003 - Verify user can remove item from cart")
    public void TC_ShoppingCart_003_removeItemFromCart() throws InterruptedException {
        // Add product to cart
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        Thread.sleep(3000);
        // Navigate to cart
        checkout.goToCart();
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"), "Shopping cart page is not loaded.");
        // Step 3: Check remove checkbox
        shopping.clickRemoveCheckbox();
        // Step 4: Click update cart button
        checkout.clickUpdateCartButton();
        // Verify cart is empty
        Assert.assertTrue(checkout.isCartEmptyMessageDisplayed("Your Shopping Cart is empty!"));
    }

    @Test(description = "TC_ShoppingCart_004 - Verify updating quantity in cart page")
    public void TC_ShoppingCart_004_updateQuantityInCart() throws InterruptedException {
        // Add product to cart
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        Thread.sleep(3000);
        // Navigate to cart
        checkout.goToCart();
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"), "Shopping cart page is not loaded.");
        // Step 3: Update quantity
        checkout.updateProductQuantity("5");
        // Step 4: Click Update Cart button
        checkout.clickUpdateCartButton();
        // Step 5: Verify quantity is updated
        String actualQty = checkout.getUpdatedQuantity();
        Assert.assertEquals(actualQty, "5", "Quantity in cart was not updated correctly.");
    }

    @Test(description = "TC_ShoppingCart_005 - Verify cart shows empty cart message after removing all products")
    public void TC_ShoppingCart_005_verifyCartShowsEmptyMessage() throws InterruptedException {
        // Add product to cart
        checkout.searchProduct("Smartphone");
        searchPage.clickSearchButton();
        Thread.sleep(3000);
        checkout.clickAddToCart();
        Thread.sleep(3000);
        // Step 2: Go to Cart
        checkout.goToCart();
        Assert.assertTrue(checkout.verifyPageTitle("Shopping cart"));
        // Step 3: Remove all products
        shopping.clickRemoveCheckbox();
        checkout.clickUpdateCartButton();
        // Step 4: Verify cart empty message
        Assert.assertTrue(checkout.isCartEmptyMessageDisplayed( "Your Shopping Cart is empty!"));
    }


}
