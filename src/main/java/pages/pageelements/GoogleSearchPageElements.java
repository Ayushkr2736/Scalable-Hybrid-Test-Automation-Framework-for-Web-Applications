package pages.pageelements;

import org.openqa.selenium.By;

public class GoogleSearchPageElements {
    private By searchBox = By.name("q");
    private By searchButton = By.name("btnK");

    public By getSearchBox() {
        return searchBox;
    }

    public By getSearchButton() {
        return searchButton;
    }
}
