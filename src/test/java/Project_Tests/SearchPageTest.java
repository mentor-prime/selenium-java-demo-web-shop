package Project_Tests;

import Project_Base.BaseTest;
import Project_Drivers.DriverManager;
import Project_Pages.SearchPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SearchPageTest extends BaseTest {

    SearchPage searchPage;
    WebDriver driver = DriverManager.getDriver();

    @BeforeClass
    public void setUp() {
        searchPage = new SearchPage();
        searchPage.navigateToHomePage();
    }

    @Test(description = "TC_SEARCH_001 - Verify that the search bar is displayed on the homepage")
    public void TC_SEARCH_001_verifySearchBarIsVisible() {
        // Step 2: Check if search bar is visible
        boolean isVisible = searchPage.isSearchBarVisible();
        System.out.println("Search bar visibility: " + isVisible);

        // Step 3: Assert visibility
        Assert.assertTrue(isVisible, "Search bar is not visible on the homepage!");
    }

    @Test(description = "TC_SEARCH_002 - Check input functionality in the search bar")
    public void TC_SEARCH_002_checkSearchInputFunctionality() {
        // Step 1: Navigate to homepage
        // Step 2: Enter search text
        String keyword = "Test Search";
        searchPage.enterSearchText(keyword);

        // Step 3: Verify entered text
        String actualText = searchPage.getSearchInputValue();
        System.out.println("Entered search text: " + actualText);

        // Step 4: Assert that the input is correct
        Assert.assertEquals(actualText, keyword, "Search input value does not match the expected text!");
    }

    @Test(description = "TC_SEARCH_003 - Verify that clicking the search button performs a search")
    public void TC_SEARCH_003_checkSearchByClickingButton() {
        // Step 1: Navigate to homepage
        // Step 2: Enter keyword
        String keyword = "Smartphone";
        searchPage.enterSearchText(keyword);

        // Step 3: Click search button
        searchPage.clickSearchButton();

        // Step 4: Validate that the result page contains the keyword
        boolean resultsDisplayed = searchPage.isSearchResultsDisplayed(keyword);

        // Step 5: Assertion
        Assert.assertTrue(resultsDisplayed, "Search results are not displayed for the keyword: " + keyword);
    }

    @Test(description = "TC_SEARCH_004 - Verify that pressing Enter in the search bar triggers the search")
    public void TC_SEARCH_004_checkSearchWithEnterKey() {
        // Step 1: Navigate to homepage
        // Step 2: Enter keyword
        String keyword = "Mouse";
        searchPage.enterSearchTextAndPressEnter(keyword);

        // Step 3: Verify that search results are displayed
        boolean resultsDisplayed = searchPage.isSearchResultsDisplayed(keyword);

        // Step 4: Assertion
        Assert.assertTrue(resultsDisplayed, "Search results are not displayed after pressing Enter for keyword: " + keyword);
    }

    @Test(description = "TC_SEARCH_005 - Verify search results for valid queries")
    public void TC_SEARCH_005_verifySearchResultsForValidQuery() {
        // Step 1: Navigate to homepage
        // Step 2: Enter a valid search keyword and click search
        String keyword = "Laptop";
        searchPage.enterSearchText(keyword);
        searchPage.clickSearchButton();

        // Step 3: Validate that relevant results are shown
        boolean resultsDisplayed = searchPage.isSearchResultsDisplayed(keyword);

        // Step 4: Assertion
        Assert.assertTrue(resultsDisplayed, "Search results are not displayed for valid keyword: " + keyword);
    }

}
