package org.example;

import org.testng.annotations.Test;

public class CheckoutPageTest extends BaseTest {

    // TC14: Place Order: Register while Checkout
    @Test
    public void placeOrderRegisterWhileCheckout() {
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);
        OrderPlacedPage orderPlaced = new OrderPlacedPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        addFirstProductToCart();

        home.clickCart();
        soft.assertTrue(cart.isCartPageDisplayed(), "Cart page is not displayed");
        cart.clickProceedToCheckout();
        cart.clickRegisterLogin();

        login.fillSignupForm(name, generateEmail());
        login.clickSignup();
        fillAccountDetailsAndCreate();
        soft.assertTrue(signup.getAccountCreatedText().equalsIgnoreCase("Account Created!"));
        signup.clickContinue();
        soft.assertEquals(home.getLoggedInUsername(), name);

        home.clickCart();
        cart.clickProceedToCheckout();
        soft.assertTrue(checkout.isAddressDetailsVisible(), "Address details are not visible");
        soft.assertTrue(checkout.isReviewOrderVisible(), "Review your order is not visible");

        placeOrderAndPay();
        soft.assertTrue(orderPlaced.getOrderPlacedHeader().equalsIgnoreCase("Order Placed!"));

        home.clickDeleteAccount();
        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
        deleted.clickContinue();
    }

    // TC15: Place Order: Register before Checkout
    @Test
    public void placeOrderRegisterBeforeCheckout() {
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        CheckoutPage checkout = new CheckoutPage(driver);
        OrderPlacedPage orderPlaced = new OrderPlacedPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        login.fillSignupForm(name, generateEmail());
        login.clickSignup();
        fillAccountDetailsAndCreate();
        soft.assertTrue(signup.getAccountCreatedText().equalsIgnoreCase("Account Created!"));
        signup.clickContinue();
        soft.assertEquals(home.getLoggedInUsername(), name);

        addFirstProductToCart();
        home.clickCart();
        soft.assertTrue(cart.isCartPageDisplayed(), "Cart page is not displayed");
        cart.clickProceedToCheckout();

        soft.assertTrue(checkout.isAddressDetailsVisible(), "Address details are not visible");
        soft.assertTrue(checkout.isReviewOrderVisible(), "Review your order is not visible");

        placeOrderAndPay();
        soft.assertTrue(orderPlaced.getOrderPlacedHeader().equalsIgnoreCase("Order Placed!"));

        home.clickDeleteAccount();
        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
        deleted.clickContinue();
    }
}