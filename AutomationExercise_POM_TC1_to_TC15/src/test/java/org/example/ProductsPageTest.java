package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class ProductsPageTest extends BaseTest {

    @DataProvider(name = "searchData")
    public Object[][] searchData() {
        return new Object[][]{
                {"Blue Top"},
                {"T-Shirt"},
                {"Jeans"}
        };
    }

    // TC9: Search Product
    @Test(dataProvider = "searchData")
    public void searchProduct(String keyword) {
        HomePage home = new HomePage(driver);
        ProductsPage products = new ProductsPage(driver);

        home.clickProducts();
        soft.assertTrue(products.getPageHeader().equalsIgnoreCase("All Products"));

        products.searchProduct(keyword);
        soft.assertTrue(products.getPageHeader().equalsIgnoreCase("Searched Products"));

        List<String> names = products.getProductNames();
        soft.assertFalse(names.isEmpty(), "No search results for: " + keyword);
        for (String productName : names) {
            soft.assertTrue(productName.toLowerCase().contains(keyword.toLowerCase()),
                    "Unrelated product in results: " + productName);
        }
    }
}