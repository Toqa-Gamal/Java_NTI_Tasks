package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AELoginPage extends BasePage {

    public AELoginPage(WebDriver driver) {
        super(driver);
    }

    // Signup section
    private final By signupHeaderLocator = By.cssSelector("div.signup-form h2");
    private final By signupNameLocator = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailLocator = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButtonLocator = By.cssSelector("button[data-qa='signup-button']");
    private final By signupErrorLocator = By.cssSelector("form[action='/signup'] p");

    // Login section
    private final By loginHeaderLocator = By.cssSelector("div.login-form h2");
    private final By loginEmailLocator = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordLocator = By.cssSelector("input[data-qa='login-password']");
    private final By loginButtonLocator = By.cssSelector("button[data-qa='login-button']");
    private final By loginErrorLocator = By.cssSelector("form[action='/login'] p");

    public String getSignupHeader() {
        return getText(signupHeaderLocator);
    }

    public String getLoginHeader() {
        return getText(loginHeaderLocator);
    }

    public void fillSignupForm(String name, String email) {
        type(signupNameLocator, name);
        type(signupEmailLocator, email);
    }

    public void clickSignup() {
        myClick(signupButtonLocator);
    }

    public void fillLoginForm(String email, String password) {
        type(loginEmailLocator, email);
        type(loginPasswordLocator, password);
    }

    public void clickLogin() {
        myClick(loginButtonLocator);
    }

    public String getLoginError() {
        return getText(loginErrorLocator);
    }

    public String getSignupError() {
        return getText(signupErrorLocator);
    }
}
