package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends BasePage {

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    private final By accountInfoHeaderLocator = By.cssSelector("div.login-form h2.title b");
    private final By titleMrsLocator = By.id("id_gender2");
    private final By passwordLocator = By.id("password");
    private final By daysLocator = By.id("days");
    private final By monthsLocator = By.id("months");
    private final By yearsLocator = By.id("years");
    private final By newsletterLocator = By.id("newsletter");
    private final By offersLocator = By.id("optin");
    private final By firstNameLocator = By.id("first_name");
    private final By lastNameLocator = By.id("last_name");
    private final By companyLocator = By.id("company");
    private final By address1Locator = By.id("address1");
    private final By address2Locator = By.id("address2");
    private final By countryLocator = By.id("country");
    private final By stateLocator = By.id("state");
    private final By cityLocator = By.id("city");
    private final By zipcodeLocator = By.id("zipcode");
    private final By mobileLocator = By.id("mobile_number");
    private final By createAccountButtonLocator = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedLocator = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButtonLocator = By.cssSelector("a[data-qa='continue-button']");

    public String getAccountInfoHeader() {
        return getText(accountInfoHeaderLocator);
    }

    public void fillAccountInformation(String password, String day, String month, String year) {
        selectCheckBox(titleMrsLocator);
        type(passwordLocator, password);
        selectByText(daysLocator, day);
        selectByText(monthsLocator, month);
        selectByText(yearsLocator, year);
    }

    public void selectNewsletterAndOffers() {
        selectCheckBox(newsletterLocator);
        selectCheckBox(offersLocator);
    }

    public void fillAddressInformation(String firstName, String lastName, String company,
                                       String address1, String address2, String country,
                                       String state, String city, String zipcode, String mobile) {
        type(firstNameLocator, firstName);
        type(lastNameLocator, lastName);
        type(companyLocator, company);
        type(address1Locator, address1);
        type(address2Locator, address2);
        selectByText(countryLocator, country);
        type(stateLocator, state);
        type(cityLocator, city);
        type(zipcodeLocator, zipcode);
        type(mobileLocator, mobile);
    }

    public void clickCreateAccount() {
        myClick(createAccountButtonLocator);
    }

    public String getAccountCreatedText() {
        return getText(accountCreatedLocator);
    }

    public void clickContinue() {
        myClick(continueButtonLocator);
    }
}
