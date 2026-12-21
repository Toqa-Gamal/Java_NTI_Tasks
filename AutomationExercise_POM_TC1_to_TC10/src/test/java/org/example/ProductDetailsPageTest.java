package org.example;

import org.testng.annotations.Test;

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
}