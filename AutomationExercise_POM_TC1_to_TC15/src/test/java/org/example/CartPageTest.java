package org.example;

import org.testng.annotations.Test;

import java.util.List;

public class CartPageTest extends BaseTest {

    private int toNumber(String text) {
        return Integer.parseInt(text.replaceAll("[^0-9]", ""));
    }

    // TC11: Verify Subscription in Cart page
    @Test
    public void verifySubscriptionInCartPage() {
        HomePage home = new HomePage(driver);
        CartPage cart = new CartPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickCart();

        soft.assertTrue(cart.getSubscriptionHeader().equalsIgnoreCase("Subscription"));
        cart.subscribe(generateEmail());
        soft.assertEquals(cart.getSubscribeSuccessMessage(), "You have been successfully subscribed!");
    }

    // TC12: Add Products in Cart
    @Test
    public void addProductsInCart() {
        HomePage home = new HomePage(driver);
        ProductsPage products = new ProductsPage(driver);
        CartModal modal = new CartModal(driver);
        CartPage cart = new CartPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickProducts();

        String firstName = products.getProductNameAt(0);
        String firstPrice = products.getProductPriceAt(0);
        String secondName = products.getProductNameAt(1);
        String secondPrice = products.getProductPriceAt(1);

        products.addProductToCart(0);
        modal.clickContinueShopping();
        products.addProductToCart(1);
        modal.clickViewCart();

        List<String> names = cart.getProductNames();
        List<String> prices = cart.getProductPrices();
        List<String> quantities = cart.getProductQuantities();
        List<String> totals = cart.getProductTotals();

        soft.assertEquals(names.size(), 2, "Both products should be in the cart");
        soft.assertTrue(names.contains(firstName), "First product is not in the cart");
        soft.assertTrue(names.contains(secondName), "Second product is not in the cart");
        soft.assertTrue(prices.contains(firstPrice), "First product price is wrong");
        soft.assertTrue(prices.contains(secondPrice), "Second product price is wrong");

        for (int i = 0; i < names.size(); i++) {
            soft.assertEquals(quantities.get(i), "1", "Quantity is wrong for " + names.get(i));
            soft.assertEquals(toNumber(totals.get(i)), toNumber(prices.get(i)) * toNumber(quantities.get(i)),
                    "Total price is wrong for " + names.get(i));
        }
    }
}