package org.example;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AutomationExerciseTest extends BaseTest {

    private final String name = "ToqaTest";
    private final String password = "Test@1234";

    // بيشتغل بعد BaseTest.start() وبيفتح موقع automationexercise بدل saucedemo
    @BeforeMethod
    public void openAutomationExercise() {
        driver.get("https://automationexercise.com/");
    }

    // Helper: بتعمل account جديد بـ email unique وبتسيب اليوزر logged in
    private String createNewUser() {
        String email = "toqa" + System.currentTimeMillis() + "@test.com";

        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);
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

    // TC1: Register User
    @Test
    public void registerUser() {
        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        String email = "toqa" + System.currentTimeMillis() + "@test.com";

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        soft.assertEquals(login.getSignupHeader(), "New User Signup!");

        login.fillSignupForm(name, email);
        login.clickSignup();
        soft.assertTrue(signup.getAccountInfoHeader().equalsIgnoreCase("Enter Account Information"));

        signup.fillAccountInformation(password, "10", "May", "2000");
        signup.selectNewsletterAndOffers();
        signup.fillAddressInformation("Toqa", "Gamal", "Test Co", "Street 1", "Street 2",
                "Canada", "Cairo", "Cairo", "12345", "01000000000");
        signup.clickCreateAccount();
        soft.assertTrue(signup.getAccountCreatedText().equalsIgnoreCase("Account Created!"));

        signup.clickContinue();
        soft.assertEquals(home.getLoggedInUsername(), name);

        home.clickDeleteAccount();
        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
        deleted.clickContinue();
    }

    // TC2: Login User with correct email and password
    @Test
    public void loginWithCorrectCredentials() {
        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        String email = createNewUser();
        home.clickLogout();

        soft.assertEquals(login.getLoginHeader(), "Login to your account");
        login.fillLoginForm(email, password);
        login.clickLogin();
        soft.assertEquals(home.getLoggedInUsername(), name);

        home.clickDeleteAccount();
        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
    }

    // TC3: Login User with incorrect email and password
    @Test
    public void loginWithIncorrectCredentials() {
        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        soft.assertEquals(login.getLoginHeader(), "Login to your account");

        login.fillLoginForm("wrong_email@test.com", "WrongPass123");
        login.clickLogin();
        soft.assertEquals(login.getLoginError(), "Your email or password is incorrect!");
    }

    // TC4: Logout User
    @Test
    public void logoutUser() {
        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);

        String email = createNewUser();
        home.clickLogout();

        soft.assertEquals(login.getLoginHeader(), "Login to your account");
        login.fillLoginForm(email, password);
        login.clickLogin();
        soft.assertEquals(home.getLoggedInUsername(), name);

        home.clickLogout();
        soft.assertTrue(driver.getCurrentUrl().contains("/login"), "User is not on login page");
        soft.assertEquals(login.getLoginHeader(), "Login to your account");
    }

    // TC5: Register User with existing email
    @Test
    public void registerWithExistingEmail() {
        HomePage home = new HomePage(driver);
        AELoginPage login = new AELoginPage(driver);

        String email = createNewUser();
        home.clickLogout();

        soft.assertEquals(login.getSignupHeader(), "New User Signup!");
        login.fillSignupForm(name, email);
        login.clickSignup();
        soft.assertEquals(login.getSignupError(), "Email Address already exist!");
    }
}
