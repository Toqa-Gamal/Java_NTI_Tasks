package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    public WebDriver driver;
    public SoftAssert soft;

    protected final String name = "ToqaTest";
    protected final String password = "Test@1234";

    @BeforeMethod
    public void start(Method method){

        ChromeDriver chromeDriver = new ChromeDriver();

        // Block ad domains through Chrome DevTools Protocol
        chromeDriver.executeCdpCommand("Network.enable", new HashMap<>());
        Map<String, Object> blocked = new HashMap<>();
        blocked.put("urls", Arrays.asList(
                "*googlesyndication.com*",
                "*doubleclick.net*",
                "*googleadservices.com*",
                "*adservice.google.com*",
                "*pagead2*"
        ));
        chromeDriver.executeCdpCommand("Network.setBlockedURLs", blocked);

        driver = chromeDriver;
        driver.manage().window().maximize();
        soft = new SoftAssert();
        driver.get("https://automationexercise.com/");

    }

    @AfterMethod
    public void finish(ITestResult result){
        soft.assertAll();
        driver.quit();
    }

   
    protected String generateEmail() {
        return "toqa" + System.currentTimeMillis() + "@test.com";
    }


    protected String createNewUser() {
        String email = generateEmail();

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);

        home.clickSignupLogin();
        login.fillSignupForm(name, email);
        login.clickSignup();

        signup.fillAccountInformation(password, "10", "May", "2000");
        signup.selectNewsletterAndOffers();
        signup.fillAddressInformation("Toqa", "Gamal", "Test Co", "Street 1", "Street 2",
                "Canada", "Cairo", "Cairo", "12345", "01000000000");
        signup.clickCreateAccount();
        signup.clickContinue();
        return email;
    }

    // Creates a new account with the given name and password and leaves the user logged in
    protected String createNewUser(String userName, String userPassword) {
        String email = generateEmail();

        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);

        home.clickSignupLogin();
        login.fillSignupForm(userName, email);
        login.clickSignup();

        signup.fillAccountInformation(userPassword, "10", "May", "2000");
        signup.selectNewsletterAndOffers();
        signup.fillAddressInformation("Toqa", "Gamal", "Test Co", "Street 1", "Street 2",
                "Canada", "Cairo", "Cairo", "12345", "01000000000");
        signup.clickCreateAccount();
        signup.clickContinue();
        return email;
    }

}
