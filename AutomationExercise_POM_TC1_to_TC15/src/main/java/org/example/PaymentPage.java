package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends BasePage {

    public PaymentPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[data-qa='name-on-card']")
    private WebElement nameOnCardField;

    @FindBy(css = "input[data-qa='card-number']")
    private WebElement cardNumberField;

    @FindBy(css = "input[data-qa='cvc']")
    private WebElement cvcField;

    @FindBy(css = "input[data-qa='expiry-month']")
    private WebElement expiryMonthField;

    @FindBy(css = "input[data-qa='expiry-year']")
    private WebElement expiryYearField;

    @FindBy(css = "button[data-qa='pay-button']")
    private WebElement payButton;

    public void fillPaymentDetails(String nameOnCard, String cardNumber, String cvc,
                                   String expiryMonth, String expiryYear) {
        type(nameOnCardField, nameOnCard);
        type(cardNumberField, cardNumber);
        type(cvcField, cvc);
        type(expiryMonthField, expiryMonth);
        type(expiryYearField, expiryYear);
    }

    public void clickPayAndConfirm() {
        myClick(payButton);
    }
}