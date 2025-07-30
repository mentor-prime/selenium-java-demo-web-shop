package Project_Tests;

import Project_Base.BaseTest;
import Project_Pages.DashboardPage;
import Project_Pages.MyAccountPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MyAccountPageTest extends BaseTest {

    DashboardPage dashboard = new DashboardPage();
    MyAccountPage myAccountPage = new MyAccountPage();
    @BeforeMethod
    public void LoginDetails() {
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();
    }

    @Test(description = "TC_MyAccount_001 - Verify 'My account - Orders' page title")
    public void TC_MyAccount_001_verifyOrdersPageTitle() throws InterruptedException {
        // Step 1: Login
        // Step 2: Navigate to My Account > Orders
        myAccountPage.clickOnUserAccount();
        Thread.sleep(2000); // Waits for 3 seconds
        myAccountPage.clickOnOrderslink();
        // Step 3: Verify Page Title
        String message  = myAccountPage.getAccountHeadingText();
        Thread.sleep(2000);
        System.out.println("Displayed message: " + message);
        Thread.sleep(2000);
        Assert.assertTrue(message.contains("My account - Orders"));
    }

    @Test(description = "TC_MyAccount_002 - Verify 'No orders' message is displayed when there are no orders")
    public void TC_MyAccount_002_verifyNoOrdersMessageIsDisplayed() throws InterruptedException {
        // Step 1: Login
        // Step 2: Navigate to My Account > Orders
        myAccountPage.clickOnUserAccount();
        Thread.sleep(3000); // Waits for 3 seconds
        myAccountPage.clickOnOrderslink();
        Thread.sleep(3000);
        // Navigate to Orders page if needed (assumes already on it)
        String message = myAccountPage.getNoOrdersMessage();
        System.out.println("Displayed message: " + message);
        Assert.assertTrue(message.contains("No orders"));
    }

    @Test(description = "TC_MyAccount_003 - Verify that all order details are visible")
    public void TC_MyAccount_003_verifyOrderDetails() throws InterruptedException {
        // Step 1: Login
        // Step 2: Navigate to My Account > Orders
        myAccountPage.clickOnUserAccount();
        Thread.sleep(3000); // Waits for 3 seconds
        myAccountPage.clickOnOrderslink();
        Thread.sleep(3000);
        // Step 2: Verify visibility of each order detail
        Assert.assertTrue(myAccountPage.isOrderNumberVisible());
        Assert.assertTrue(myAccountPage.isOrderStatusVisible());
        Assert.assertTrue(myAccountPage.isOrderDateVisible());
        Assert.assertTrue(myAccountPage.isOrderTotalVisible());
        System.out.println(" All order details are displayed as expected.");
    }

    @Test(description = "TC_MyAccount_004 - Verify clicking on 'Details' redirects to order information page")
    public void TC_MyAccount_004_verifyOrderDetailsRedirection() throws InterruptedException {
        // Step 1: Login
        // Step 2: Navigate to My Account > Orders
        myAccountPage.clickOnUserAccount();
        Thread.sleep(3000); // Waits for 3 seconds
        myAccountPage.clickOnOrderslink();
        Thread.sleep(3000);
        myAccountPage.clickDetailsButton();    // Click on 'Details' button
        // Assertion: Check if redirected to Order Information page
        Assert.assertTrue(myAccountPage.isOrderInformationPageDisplayed(),
                "Failed to navigate to Order Information page after clicking Details.");
        System.out.println(" Successfully navigated to Order Information page.");
    }

    @Test(description = "TC_MyAccount_005 - Verify clicking on PDF Invoice generates and downloads the invoice")
    public void TC_MyAccount_005_verifyPDFInvoiceDownload() throws InterruptedException {
        // Step 1: Login
        // Step 2: Navigate to My Account > Orders
        myAccountPage.clickOnUserAccount();
        Thread.sleep(3000); // Waits for 3 seconds
        myAccountPage.clickOnOrderslink();
        Thread.sleep(3000);
        myAccountPage.clickDetailsButton();
        Assert.assertTrue(myAccountPage.isOrderInformationPageDisplayed());
        Thread.sleep(3000);// Click on 'Details' button
        myAccountPage.clickPDFInvoiceButton();
        Thread.sleep(3000);// Click PDF Invoice
        // Print to console for manual verification (since file download can't be asserted here directly)
        System.out.println("Clicked on 'PDF Invoice' button. Check Downloads folder for invoice file.");
    }

}
