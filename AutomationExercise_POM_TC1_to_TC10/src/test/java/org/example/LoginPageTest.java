package org.example;

import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;

public class LoginPageTest extends BaseTest {

    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        return new Object[][]{
                {"ToqaTest", "Test@1234"},
                {"QaUser", "Pass#5678"},
                {"AutomationUser", "Auto$9012"}
        };
    }

    // TC2: Login User with correct email and password
    @Test(dataProvider = "validLoginData")
    public void loginWithCorrectCredentials(String userName, String userPassword) {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        String email = createNewUser(userName, userPassword);
        home.clickLogout();

        soft.assertEquals(login.getLoginHeader(), "Login to your account");
        login.fillLoginForm(email, userPassword);
        login.clickLogin();
        soft.assertEquals(home.getLoggedInUsername(), userName);

        home.clickDeleteAccount();
        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"wrong_email@test.com", "WrongPass123"},
                {"nouser@test.com", "12345678"},
                {"another_wrong@test.com", "Test@1234"}
        };
    }

    // TC3: Login User with incorrect email and password
    @Test(dataProvider = "invalidLoginData")
    public void loginWithIncorrectCredentials(String wrongEmail, String wrongPassword) {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickSignupLogin();
        soft.assertEquals(login.getLoginHeader(), "Login to your account");

        login.fillLoginForm(wrongEmail, wrongPassword);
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
