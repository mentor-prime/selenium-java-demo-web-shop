package Pages;

import Drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import Locators.CheckoutLocators;
import org.openqa.selenium.support.ui.Select;


public class CheckoutPage {
    WebDriver driver = DriverManager.getDriver();

    public void clickAddToCart() {
        driver.findElement(CheckoutLocators.addToCartBtn).click();
    }

    public void goToCart() {
        driver.findElement(CheckoutLocators.shoppingCartButton).click();
//        driver.findElement(CheckoutLocators.goToCartButton).click();
    }

    public void searchProduct(String productName) {
        driver.findElement(CheckoutLocators.searchBoxText).sendKeys(productName);
    }

    public void acceptTermsAndConditions() {
        driver.findElement(CheckoutLocators.termsAndCondition).click();
    }

    public void proceedToCheckout() {
        driver.findElement(CheckoutLocators.checkOut).click();
    }

    public void selectAddNewAddress() {
        new Select(driver.findElement(CheckoutLocators.billingAddressDropdown)).selectByVisibleText("New Address");
    }

    public void clickContinueBilling() {
        driver.findElement(CheckoutLocators.continueButton).click();
    }

    public void clickContinueShippingSave() {
        driver.findElement(CheckoutLocators.continueShippingsaveBtn).click();
    }

    public void selectShippingMethod(String method) {
        switch (method) {
            case "Ground (0.00)":
                driver.findElement(CheckoutLocators.groundShippingOption).click();
                break;
            case "Next Day Air (0.00)":
                driver.findElement(CheckoutLocators.nextDayShippingOption).click();
                break;
            case "2nd Day Air (0.00)":
                driver.findElement(CheckoutLocators.secondDayShippingOption).click();
                break;
        }
    }

    public void clickContinueShippingMethod() {
        driver.findElement(CheckoutLocators.continueShippingMethod).click();
    }

    public void selectPaymentMethod(String method) {
        switch (method) {
            case "Cash On Delivery (COD) (7.00)":
                driver.findElement(CheckoutLocators.COD).click();
                break;
            case "Check / Money Order (5.00)":
                driver.findElement(CheckoutLocators.Check_MoneyOrder).click();
                break;
            case "Credit Card":
                driver.findElement(CheckoutLocators.creditCard).click();
                break;
            case "Purchase Order":
                driver.findElement(CheckoutLocators.purchaseOrder).click();
                break;
        }
    }

    public void clickContinuePaymentMethod() {
        driver.findElement(CheckoutLocators.continuePayment).click();
    }

    public boolean isCODConfirmationVisible() {
        return driver.findElement(CheckoutLocators.paymentConfirmationText_COD).isDisplayed();
    }

    public void clickContinuePaymentInfo() {
        driver.findElement(CheckoutLocators.continuePaymentInfo).click();
    }

    public void enterCreditCardDetails(String cardTypeValue, String holderName, String number, String month, String year, String code) {
        new Select(driver.findElement(CheckoutLocators.cardType)).selectByVisibleText(cardTypeValue);
        driver.findElement(CheckoutLocators.cardHolderName).sendKeys(holderName);
        driver.findElement(CheckoutLocators.cardNumber).sendKeys(number);
        new Select(driver.findElement(CheckoutLocators.expireMonth)).selectByVisibleText(month);
        new Select(driver.findElement(CheckoutLocators.expireYear)).selectByVisibleText(year);
        driver.findElement(CheckoutLocators.cardCode).sendKeys(code);
    }

    public void clickContinueViaCard() {
        driver.findElement(CheckoutLocators.continuePaymentViaCard).click();
    }

    public boolean isConfirmOrderVisible() {
        return driver.findElement(CheckoutLocators.assertConfirmOrder).isDisplayed();
    }

    public void clickConfirmOrder() {
        driver.findElement(CheckoutLocators.confirmBtn).click();
    }

    public boolean isOrderConfirmationDisplayed() {
        return driver.findElement(CheckoutLocators.assertOrderConfirmation).getText().contains("successfully processed");
    }

    public void clickFinalContinueButton() {
        driver.findElement(CheckoutLocators.lastBtn).click();
    }

    public boolean verifyPageTitle(String expectedTitle) {
        return driver.findElement(CheckoutLocators.pageHeading).getText().equals(expectedTitle);
    }

    public boolean isCartEmptyMessageDisplayed(String expectedMessage) {
        String actualMessage = driver.findElement(CheckoutLocators.cartEmptyMessage).getText();
        return actualMessage.equals(expectedMessage);
    }

    // 1. Update quantity input field
    public void updateProductQuantity(String quantity) {
        driver.findElement(CheckoutLocators.quantityInput).clear();
        driver.findElement(CheckoutLocators.quantityInput).sendKeys(quantity);
    }

    // 2. Click the 'Update cart' button
    public void clickUpdateCartButton() {
        driver.findElement(CheckoutLocators.updateCartButton).click();
    }

    // 3. Get the updated quantity value
    public String getUpdatedQuantity() {
        return driver.findElement(CheckoutLocators.quantityInput).getAttribute("value");
    }

    // Enters a coupon/promo code
    public void enterCouponCode(String code) {
        driver.findElement(CheckoutLocators.couponCodeField).clear();
        driver.findElement(CheckoutLocators.couponCodeField).sendKeys(code);
    }

    // Clicks the "Apply" button for promo code
    public void clickApplyCouponCode() {
        driver.findElement(CheckoutLocators.applyCouponButton).click();
    }

    // Verifies if an error message is displayed
    public boolean isInvalidCouponCodeMessageDisplayed() {
        return driver.findElement(CheckoutLocators.invalidCouponMessage).isDisplayed();
    }




}
