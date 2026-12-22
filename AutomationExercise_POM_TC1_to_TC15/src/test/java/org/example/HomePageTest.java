package org.example;

import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    // TC4: Logout User
    @Test
    public void logoutUser() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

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

    // TC10: Verify Subscription in home page
    @Test
    public void verifySubscription() {
        HomePage home = new HomePage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        soft.assertTrue(home.getSubscriptionHeader().equalsIgnoreCase("Subscription"));

        home.subscribe(generateEmail());
        soft.assertEquals(home.getSubscribeSuccessMessage(), "You have been successfully subscribed!");
    }
}
