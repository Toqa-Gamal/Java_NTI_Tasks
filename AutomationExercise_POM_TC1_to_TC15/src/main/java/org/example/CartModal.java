package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartModal extends BasePage {

    public CartModal(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "#cartModal button.close-modal")
    private WebElement continueShoppingButton;

    @FindBy(css = "#cartModal a[href='/view_cart']")
    private WebElement viewCartLink;

    public void clickContinueShopping() {
        myClick(continueShoppingButton);
    }

    public void clickViewCart() {
        myClick(viewCartLink);
    }
}