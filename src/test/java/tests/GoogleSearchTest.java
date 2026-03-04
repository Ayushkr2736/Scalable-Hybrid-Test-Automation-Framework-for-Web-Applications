package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import core.logsetup.Log;
import pages.GoogleSearchPage;

public class GoogleSearchTest extends BaseTest {

    @Test
    public void googleSearchAutomation() {
        GoogleSearchPage googlePage = new GoogleSearchPage();

        googlePage.gotoUrl("https://www.google.com")
                .enterSearchQuery("Selenium WebDriver TestAutomation")
                .clickSearch();

        String title = googlePage.getPageTitle();
        Assert.assertTrue(title.contains("Selenium"));
        Log.info("Completed test for Google Search Automation.");
    }
}
