package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountDeletedPage extends BasePage {

    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }

    private final By accountDeletedLocator = By.cssSelector("h2[data-qa='account-deleted']");
    private final By continueButtonLocator = By.cssSelector("a[data-qa='continue-button']");

    public String getAccountDeletedText() {
        return getText(accountDeletedLocator);
    }

    public void clickContinue() {
        myClick(continueButtonLocator);
    }
}
