package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import core.logsetup.Log;
import pages.ECommercePage;

public class ECommerceAddToCartTest extends BaseTest {

    @Test
    public void eCommerceAddToCartFlow() {
        ECommercePage ecommercePage = new ECommercePage();

        // Using standard SauceDemo ecommerce training site
        ecommercePage.gotoUrl("https://www.saucedemo.com/")
                .loginAsStandardUser()
                .addFirstProductToCart()
                .openCart();

        int cartCount = ecommercePage.getCartItemCount();
        Assert.assertEquals(cartCount, 1, "Cart item count should be 1.");
        Log.info("Completed test for Basic e-commerce add to cart flow.");
    }
}
