
package project;

import org.openqa.selenium.By;

public class SwagRepository {

    // LOGIN MODULE
    By emailobj = By.xpath("//input[@name='user-name']");
    By passobj = By.xpath("//input[@name='password']");
    By btnobj = By.xpath("//input[@name='login-button']");

    By errorCont = By.xpath("//h3[@data-test='error']");

    // NAVIGATION MODULE
    By mnubtn = By.id("react-burger-menu-btn");
    By logoutbtn = By.id("logout_sidebar_link");

    // PRODUCT PAGE MODULE
    
    
    By productList = By.className("inventory_item");

    By productNames = By.className("inventory_item_name");

    By productPrices = By.className("inventory_item_price");

    By productImages = By.cssSelector(".inventory_item_img img");

    By sortDropdown = By.className("product_sort_container");

    // PRODUCT ADD TO CART BUTTONS
    By addBackpack = By.xpath(
        "//button[@data-test='add-to-cart-sauce-labs-backpack']");

    By addBikeLight = By.xpath(
        "//button[@data-test='add-to-cart-sauce-labs-bike-light']");

    By addBoltTShirt = By.xpath(
        "//button[@data-test='add-to-cart-sauce-labs-bolt-t-shirt']");

    // CART MODULE
    By cartIcon = By.className("shopping_cart_link");

    By cartBadge = By.className("shopping_cart_badge");

    By cartItems = By.className("cart_item");

    By removeBackpack = By.xpath(
        "//button[@data-test='remove-sauce-labs-backpack']");

    // CHECKOUT MODULE
    By checkoutBtn = By.id("checkout");

    By firstName = By.id("first-name");

    By lastName = By.id("last-name");

    By postalCode = By.id("postal-code");

    By continueBtn = By.id("continue");

    By finishBtn = By.id("finish");

    By checkoutError = By.xpath(
        "//h3[@data-test='error']");

    By orderConfirmation = By.className("complete-header");

    // PRODUCT DETAILS MODULE
    By productDetailName = By.className("inventory_details_name");

}
