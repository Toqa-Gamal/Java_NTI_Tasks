package org.example;

import org.testng.annotations.Test;

public class SignupPageTest extends BaseTest {

    // TC1: Register User
    @Test
    public void registerUser() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        SignupPage signup = new SignupPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        soft.assertEquals(login.getSignupHeader(), "New User Signup!");

        login.fillSignupForm(name, generateEmail());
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
}
