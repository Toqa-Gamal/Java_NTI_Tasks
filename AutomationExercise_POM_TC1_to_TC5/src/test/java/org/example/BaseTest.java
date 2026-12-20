package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.lang.reflect.Method;

public class BaseTest {

    public WebDriver driver;
    public SoftAssert soft;

    protected final String name = "ToqaTest";
    protected final String password = "Test@1234";

    @BeforeMethod
    public void start(Method method){

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        soft = new SoftAssert();
        driver.get("https://automationexercise.com/");

    }

    @AfterMethod
    public void finish(ITestResult result){
        soft.assertAll();
        driver.quit();
    }

    // email unique لكل test
    protected String generateEmail() {
        return "toqa" + System.currentTimeMillis() + "@test.com";
    }

    // بتعمل account جديد وبتسيب اليوزر logged in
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
}
