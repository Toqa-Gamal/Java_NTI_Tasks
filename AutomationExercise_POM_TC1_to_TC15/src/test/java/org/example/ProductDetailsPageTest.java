package org.example;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class ProductDetailsPageTest extends BaseTest {

    // TC8: Verify All Products and product detail page
    @Test
    public void verifyAllProductsAndProductDetails() {
        HomePage home = new HomePage(driver);
        ProductsPage products = new ProductsPage(driver);
        ProductDetailsPage details = new ProductDetailsPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickProducts();

        soft.assertTrue(products.getPageHeader().equalsIgnoreCase("All Products"));
        soft.assertTrue(products.isProductsListVisible(), "Products list is not visible");

        products.clickFirstViewProduct();

        soft.assertTrue(driver.getCurrentUrl().contains("product_details"), "User is not on product details page");
        soft.assertTrue(details.isProductNameVisible(), "Product name is not visible");
        soft.assertTrue(details.isCategoryVisible(), "Category is not visible");
        soft.assertTrue(details.isPriceVisible(), "Price is not visible");
        soft.assertTrue(details.isAvailabilityVisible(), "Availability is not visible");
        soft.assertTrue(details.isConditionVisible(), "Condition is not visible");
        soft.assertTrue(details.isBrandVisible(), "Brand is not visible");
    }
    @DataProvider(name = "quantityData")
    public Object[][] quantityData() {
        return new Object[][]{
                {"4"},
                {"1"},
                {"10"}
        };
    }

    // TC13: Verify Product quantity in Cart
    @Test(dataProvider = "quantityData")
    public void verifyProductQuantityInCart(String quantity) {
        HomePage home = new HomePage(driver);
        ProductDetailsPage details = new ProductDetailsPage(driver);
        CartModal modal = new CartModal(driver);
        CartPage cart = new CartPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickFirstViewProduct();

        soft.assertTrue(driver.getCurrentUrl().contains("product_details"), "Product details page is not opened");
        String productName = details.getProductName();

        details.setQuantity(quantity);
        details.clickAddToCart();
        modal.clickViewCart();

        soft.assertEquals(cart.getProductNames().get(0), productName);
        soft.assertEquals(cart.getProductQuantities().get(0), quantity);
    }
}