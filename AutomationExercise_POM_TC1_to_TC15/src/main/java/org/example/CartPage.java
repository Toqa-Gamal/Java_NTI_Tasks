package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "ol.breadcrumb li.active")
    private WebElement breadcrumb;

    @FindBy(css = "td.cart_description h4 a")
    private List<WebElement> productNames;

    @FindBy(css = "td.cart_price p")
    private List<WebElement> productPrices;

    @FindBy(css = "td.cart_quantity button")
    private List<WebElement> productQuantities;

    @FindBy(css = "p.cart_total_price")
    private List<WebElement> productTotals;

    @FindBy(css = "a.check_out")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = "#checkoutModal a[href='/login']")
    private WebElement registerLoginLink;

    @FindBy(css = "#footer .single-widget h2")
    private WebElement subscriptionHeader;

    @FindBy(id = "susbscribe_email")
    private WebElement subscribeEmailField;

    @FindBy(id = "subscribe")
    private WebElement subscribeButton;

    @FindBy(id = "success-subscribe")
    private WebElement subscribeSuccessMessage;

    public boolean isCartPageDisplayed() {
        return getText(breadcrumb).equalsIgnoreCase("Shopping Cart");
    }

    public List<String> getProductNames() {
        return getTexts(productNames);
    }

    public List<String> getProductPrices() {
        return getTexts(productPrices);
    }

    public List<String> getProductQuantities() {
        return getTexts(productQuantities);
    }

    public List<String> getProductTotals() {
        return getTexts(productTotals);
    }

    private List<String> getTexts(List<WebElement> elements) {
        wait.until(ExpectedConditions.visibilityOfAllElements(elements));
        List<String> texts = new ArrayList<>();
        for (WebElement element : elements) {
            texts.add(element.getText());
        }
        return texts;
    }

    public void clickProceedToCheckout() {
        myClick(proceedToCheckoutButton);
    }

    public void clickRegisterLogin() {
        myClick(registerLoginLink);
    }

    public String getSubscriptionHeader() {
        scrollToElement(subscriptionHeader);
        return getText(subscriptionHeader);
    }

    public void subscribe(String email) {
        type(subscribeEmailField, email);
        myClick(subscribeButton);
    }

    public String getSubscribeSuccessMessage() {
        return getText(subscribeSuccessMessage);
    }
}