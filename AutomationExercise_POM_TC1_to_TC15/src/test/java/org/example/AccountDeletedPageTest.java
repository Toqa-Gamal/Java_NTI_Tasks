package org.example;

import org.testng.annotations.Test;

public class AccountDeletedPageTest extends BaseTest {

    @Test
    public void deleteAccount() {
        HomePage home = new HomePage(driver);
        AccountDeletedPage deleted = new AccountDeletedPage(driver);

        createNewUser();
        home.clickDeleteAccount();

        soft.assertTrue(deleted.getAccountDeletedText().equalsIgnoreCase("Account Deleted!"));
        deleted.clickContinue();
        soft.assertTrue(home.isHomePageVisible(), "User is not back on home page");
    }
}
