package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[contains(.,'Address Details')]")
    private WebElement addressDetailsHeader;

    @FindBy(xpath = "//h2[contains(.,'Review Your Order')]")
    private WebElement reviewOrderHeader;

    @FindBy(css = "textarea[name='message']")
    private WebElement commentField;

    @FindBy(css = "a[href='/payment']")
    private WebElement placeOrderButton;

    public boolean isAddressDetailsVisible() {
        return isDisplayed(addressDetailsHeader);
    }

    public boolean isReviewOrderVisible() {
        return isDisplayed(reviewOrderHeader);
    }

    public void enterComment(String comment) {
        type(commentField, comment);
    }

    public void clickPlaceOrder() {
        myClick(placeOrderButton);
    }
}