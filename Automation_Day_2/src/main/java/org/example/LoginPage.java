package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }
    private final By usernameLocator = By.cssSelector("input[data-test=\"username\"]");
    private final By passwordLocator = By.cssSelector("input[data-test=\"password\"]");
    private final By loginButtonLocator = By.cssSelector("input[data-test=\"login-button\"]");
    private final By errorMessageContainerLocator = By.cssSelector("div[class=\"error-message-container\"]");

    public void fillLoginPage(String username, String password){
        type(usernameLocator,username);
        type(passwordLocator,password);
    }
    public void submitForm(){
        myClick(loginButtonLocator );

    }

    public String DisplayErrorMSg(){

       isDisplayed(errorMessageContainerLocator);
       return getText(errorMessageContainerLocator);

    }


}
