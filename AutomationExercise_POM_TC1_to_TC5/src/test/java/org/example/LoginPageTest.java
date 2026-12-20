package org.example;

import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {

    // TC2: Login User with correct email and password
    @Test
    public void loginWithCorrectCredentials() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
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
        LoginPage login = new LoginPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        soft.assertEquals(login.getLoginHeader(), "Login to your account");

        login.fillLoginForm("wrong_email@test.com", "WrongPass123");
        login.clickLogin();
        soft.assertEquals(login.getLoginError(), "Your email or password is incorrect!");
    }

    // TC5: Register User with existing email
    @Test
    public void registerWithExistingEmail() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        String email = createNewUser();
        home.clickLogout();

        soft.assertEquals(login.getSignupHeader(), "New User Signup!");
        login.fillSignupForm(name, email);
        login.clickSignup();
        soft.assertEquals(login.getSignupError(), "Email Address already exist!");
    }
}
