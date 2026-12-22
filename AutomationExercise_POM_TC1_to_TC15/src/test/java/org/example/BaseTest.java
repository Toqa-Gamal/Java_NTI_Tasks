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

    // Adds the first product to the cart from the Products page and keeps shopping
    protected void addFirstProductToCart() {
        HomePage home = new HomePage(driver);
        ProductsPage products = new ProductsPage(driver);
        CartModal modal = new CartModal(driver);

        home.clickProducts();
        products.addProductToCart(0);
        modal.clickContinueShopping();
    }

    // Fills the account details on the signup page and clicks 'Create Account'
    protected void fillAccountDetailsAndCreate() {
        SignupPage signup = new SignupPage(driver);

        signup.fillAccountInformation(password, "10", "May", "2000");
        signup.selectNewsletterAndOffers();
        signup.fillAddressInformation("Toqa", "Gamal", "Test Co", "Street 1", "Street 2",
                "Canada", "Cairo", "Cairo", "12345", "01000000000");
        signup.clickCreateAccount();
    }

    // Enters a comment, places the order and pays with test card details
    protected void placeOrderAndPay() {
        CheckoutPage checkout = new CheckoutPage(driver);
        PaymentPage payment = new PaymentPage(driver);

        checkout.enterComment("Please deliver during working hours");
        checkout.clickPlaceOrder();

        payment.fillPaymentDetails("Toqa Gamal", "4111111111111111", "123", "12", "2030");
        payment.clickPayAndConfirm();
    }

}
