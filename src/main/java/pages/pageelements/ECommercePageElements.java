package pages.pageelements;

import org.openqa.selenium.By;

public class ECommercePageElements {
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    // Inventory page basics
    private By addToCartButton = By.xpath("//button[contains(text(), 'Add to cart')]");
    private By shoppingCartBadge = By.className("shopping_cart_badge");
    private By shoppingCartLink = By.className("shopping_cart_link");
    private By cartItem = By.className("cart_item");

    public By getUsernameField() {
        return usernameField;
    }

    public By getPasswordField() {
        return passwordField;
    }

    public By getLoginButton() {
        return loginButton;
    }

    public By getAddToCartButton() {
        return addToCartButton;
    }

    public By getShoppingCartBadge() {
        return shoppingCartBadge;
    }

    public By getShoppingCartLink() {
        return shoppingCartLink;
    }

    public By getCartItem() {
        return cartItem;
    }
}
