package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage{

    public ProductsPage(WebDriver driver) {
        super(driver);
    }
    private final By NewPageLocator = By.cssSelector("div[class=\"app_logo\"]");

}
