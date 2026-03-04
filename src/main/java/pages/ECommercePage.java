package pages;

import core.driver.DriverManager;
import core.logsetup.Log;
import pages.pageelements.ECommercePageElements;

public class ECommercePage {

    public ECommercePageElements elements() {
        return new ECommercePageElements();
    }

    public ECommercePage gotoUrl(String url) {
        DriverManager.getDriver().goToUrl(url);
        Log.info("Navigated to E-Commerce URL.");
        return this;
    }

    public ECommercePage loginAsStandardUser() {
        DriverManager.getDriver().findElement(elements().getUsernameField()).typeText("standard_user");
        DriverManager.getDriver().findElement(elements().getPasswordField()).typeText("secret_sauce");
        DriverManager.getDriver().findElement(elements().getLoginButton()).click();
        Log.info("Logged in as standard user in e-commerce site");
        return this;
    }

    public ECommercePage addFirstProductToCart() {
        DriverManager.getDriver().findElement(elements().getAddToCartButton()).click();
        Log.info("Clicked add to cart for the first product");
        return this;
    }

    public ECommercePage openCart() {
        DriverManager.getDriver().findElement(elements().getShoppingCartLink()).click();
        Log.info("Opened shopping cart");
        return this;
    }

    public int getCartItemCount() {
        String badgeText = DriverManager.getDriver().findElement(elements().getShoppingCartBadge()).getText();
        return Integer.parseInt(badgeText);
    }
}
