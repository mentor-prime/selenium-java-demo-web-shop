package Project_Pages;

import Project_Drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import Project_Locators.CheckoutLocators;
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

    public void clickProductName() {
        driver.findElement(CheckoutLocators.assertProductName).click();
    }

    public void selectCountry(String countryValue) {
        new Select(driver.findElement(CheckoutLocators.countryDropdown)).selectByVisibleText(countryValue);
    }

    public void selectState(String stateValue) {
        new Select(driver.findElement(CheckoutLocators.stateDropdown)).selectByVisibleText(stateValue);
    }

    public void enterZipCode(String zip) {
        driver.findElement(CheckoutLocators.zipCodeField).sendKeys(zip);
    }

    public void clickEstimateShipping() {
        driver.findElement(CheckoutLocators.estimateButton).click();
    }

    public boolean isShippingOptionsVisible() {
        return driver.findElement(CheckoutLocators.shippingOptions).isDisplayed();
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

    public void fillBillingAddress(String firstName, String lastName, String email, String country, String state,
                                   String city, String address, String zip, String phone) {
        driver.findElement(CheckoutLocators.firstNameField).sendKeys(firstName);
        driver.findElement(CheckoutLocators.lastNameField).sendKeys(lastName);
        driver.findElement(CheckoutLocators.emailField).sendKeys(email);
        new Select(driver.findElement(CheckoutLocators.countryDropdownB)).selectByVisibleText(country);

        if (driver.findElement(CheckoutLocators.stateDropdownB).isDisplayed()) {
            new Select(driver.findElement(CheckoutLocators.stateDropdownB)).selectByVisibleText(state);
        }

        driver.findElement(CheckoutLocators.cityField).sendKeys(city);
        driver.findElement(CheckoutLocators.address1Field).sendKeys(address);
        driver.findElement(CheckoutLocators.zipField).sendKeys(zip);
        driver.findElement(CheckoutLocators.phoneField).sendKeys(phone);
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
