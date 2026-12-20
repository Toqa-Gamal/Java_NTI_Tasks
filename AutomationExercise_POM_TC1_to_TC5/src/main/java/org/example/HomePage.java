package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By sliderLocator = By.id("slider");
    private final By signupLoginLinkLocator = By.cssSelector("a[href='/login']");
    private final By loggedInUsernameLocator = By.xpath("//a[contains(.,'Logged in as')]/b");
    private final By logoutLinkLocator = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLinkLocator = By.cssSelector("a[href='/delete_account']");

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
}
