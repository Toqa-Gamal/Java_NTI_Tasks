package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By sliderLocator = By.id("slider");
    private final By signupLoginLinkLocator = By.cssSelector("a[href='/login']");
    private final By loggedInUsernameLocator = By.xpath("//a[contains(.,'Logged in as')]/b");
    private final By logoutLinkLocator = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLinkLocator = By.cssSelector("a[href='/delete_account']");

    // ===== @FindBy elements =====
    @FindBy(css = ".shop-menu a[href='/contact_us']")
    private WebElement contactUsLink;

    @FindBy(css = ".shop-menu a[href='/test_cases']")
    private WebElement testCasesLink;

    @FindBy(css = ".shop-menu a[href='/products']")
    private WebElement productsLink;

    @FindBy(css = "#footer .single-widget h2")
    private WebElement subscriptionHeader;

    @FindBy(id = "susbscribe_email")
    private WebElement subscribeEmailField;

    @FindBy(id = "subscribe")
    private WebElement subscribeButton;

    @FindBy(id = "success-subscribe")
    private WebElement subscribeSuccessMessage;

    @FindBy(css = ".shop-menu a[href='/view_cart']")
    private WebElement cartLink;

    @FindBy(xpath = "(//div[@class='features_items']//a[contains(.,'View Product')])[1]")
    private WebElement firstViewProductLink;

    // ====================================


    public boolean isHomePageVisible() {
        return isDisplayed(sliderLocator);
    }

    public void clickSignupLogin() {
        myClick(signupLoginLinkLocator);
    }

    public String getLoggedInUsername() {
        return getText(loggedInUsernameLocator);
    }

    public void clickLogout() {
        myClick(logoutLinkLocator);
    }

    public void clickDeleteAccount() {
        myClick(deleteAccountLinkLocator);
    }

    // ====================================

    public void clickContactUs() { myClick(contactUsLink);}

    public void clickTestCases() { myClick(testCasesLink); }

    public void clickProducts() {  myClick(productsLink); }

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

    public void clickCart() {
        myClick(cartLink);
    }

    public void clickFirstViewProduct() {
        scrollToElement(firstViewProductLink);
        myClick(firstViewProductLink);
    }
}
