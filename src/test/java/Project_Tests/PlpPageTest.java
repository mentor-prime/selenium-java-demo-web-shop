package Project_Tests;

import Project_Pages.CheckoutPage;
import Project_Pages.DashboardPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import Project_Pages.PlpPage;

public class PlpPageTest {

    PlpPage plp = new PlpPage();
    DashboardPage dashboard = new DashboardPage();
    CheckoutPage checkout = new CheckoutPage();

    @BeforeMethod
    public void setUp() {
        dashboard.navigateToLoginPage();
        dashboard.enterEmail("test15@t.com");
        dashboard.enterPassword("qwerty@123456");
        dashboard.clickLogin();
    }

    @Test(description = "TC_PLP_001 - Verify Book Category")
    public void TC_PLP_001_verifyBookCategory() {
        plp.clickOnCategory("Books");
        checkout.verifyPageTitle("Books");
    }

    @Test(description = "TC_PLP_002: Verify Computers category displays desktops, notebooks, and accessories")
    public void TC_PLP_002_verifyComputersCategoryWithSubCategories() {
        plp.clickOnCategory("Computers");
        checkout.verifyPageTitle("Computers");
        //this function also verifies the subcategories
        plp.clickOnCategory("Desktops");
        checkout.verifyPageTitle("Desktops");
        plp.clickOnCategory("Notebooks");
        checkout.verifyPageTitle("Notebooks");
        plp.clickOnCategory("Accessories");
        checkout.verifyPageTitle("Accessories");
    }

    @Test(description = "TC_PLP_003: Verify Desktops category displays desktop items")
    public void TC_PLP_003_verifyDesktopsCategory() {
        //need to click on main category first then it select the subcategory
        plp.clickOnCategory("Computers");
        //now it clicks the subcategory
        plp.clickOnCategory("Desktops");
        checkout.verifyPageTitle("Desktops");;
    }

    @Test(description = "TC_PLP_004: Verify Notebooks category displays notebook items")
    public void TC_PLP_004_verifyNotebooksCategory() {
        //need to click on main category first then it select the subcategory
        plp.clickOnCategory("Computers");
        //now it clicks the subcategory
        plp.clickOnCategory("Notebooks");
        checkout.verifyPageTitle("Notebooks");
    }

    @Test(description = "TC_PLP_005: Verify Accessories category displays accessory items")
    public void TC_PLP_005_verifyAccessoriesCategory() {
        //need to click on main category first then it select the subcategory
        plp.clickOnCategory("Computers");
        //now it clicks the subcategory
        plp.clickOnCategory("Accessories");
        checkout.verifyPageTitle("Accessories");
    }
}
