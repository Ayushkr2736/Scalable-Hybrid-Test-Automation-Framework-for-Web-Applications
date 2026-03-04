package pages;

import core.driver.DriverManager;
import core.logsetup.Log;
import pages.pageelements.GoogleSearchPageElements;

public class GoogleSearchPage {

    public GoogleSearchPageElements elements() {
        return new GoogleSearchPageElements();
    }

    public GoogleSearchPage gotoUrl(String url) {
        DriverManager.getDriver().goToUrl(url);
        Log.info("Navigated to Google URL.");
        return this;
    }

    public GoogleSearchPage enterSearchQuery(String query) {
        DriverManager.getDriver().findElement(elements().getSearchBox()).typeText(query);
        Log.info("Entered search query: " + query);
        return this;
    }

    public GoogleSearchPage clickSearch() {
        // usually press enter or hit submit, we'll try to click the button or submit
        // form
        DriverManager.getDriver().findElement(elements().getSearchBox()).submit();
        Log.info("Submitted search query");
        return this;
    }

    public String getPageTitle() {
        return DriverManager.getDriver().getPageTitle();
    }
}
