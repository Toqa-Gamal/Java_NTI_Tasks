package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage extends BasePage {

    public ProductDetailsPage(WebDriver driver) {
        super(driver);

    }

    @FindBy(css = "div.product-information h2")
    private WebElement productName;

    @FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Category')]")
    private WebElement category;

    @FindBy(css = "div.product-information span span")
    private WebElement price;

    @FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Availability')]")
    private WebElement availability;

    @FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Condition')]")
    private WebElement condition;

    @FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Brand')]")
    private WebElement brand;

    @FindBy(id = "quantity")
    private WebElement quantityInput;

    @FindBy(css = "button.cart")
    private WebElement addToCartButton;

    public boolean isProductNameVisible() {
        return isDisplayed(productName);
    }

    public boolean isCategoryVisible() {
        return isDisplayed(category);
    }

    public boolean isPriceVisible() {
        return isDisplayed(price);
    }

    public boolean isAvailabilityVisible() {
        return isDisplayed(availability);
    }

    public boolean isConditionVisible() {
        return isDisplayed(condition);
    }

    public boolean isBrandVisible() {
        return isDisplayed(brand);
    }

    public String getProductName() {
        return getText(productName);
    }

    public void setQuantity(String quantity) {
        type(quantityInput, quantity);
    }

    public void clickAddToCart() {
        myClick(addToCartButton);
    }
}