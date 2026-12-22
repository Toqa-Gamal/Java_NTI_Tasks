package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderPlacedPage extends BasePage {

    public OrderPlacedPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "h2[data-qa='order-placed']")
    private WebElement orderPlacedHeader;

    public String getOrderPlacedHeader() {
        return getText(orderPlacedHeader);
    }
}