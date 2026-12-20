package org.example;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class LoginTest extends BaseTest{

    @DataProvider(name = "LoginCredentials")
    public Object[][] LoginCredentials() {
        return new Object[][]{
                {"standard_user"},
                {"locked_out_user"},
                {"problem_user"},
                {"performance_glitch_user"},
                {"error_user"},
                {"visual_user"}
        };
    }

    @Test(dataProvider = "LoginCredentials")
    public void verifyValidLogin(String username) {
        LoginPage login = new LoginPage(driver);


        login.fillLoginPage(username,"secret_sauce");
        login.submitForm();
    }

    @Test
    public void verifyInValidLogin() {
        LoginPage login = new LoginPage(driver);

        login.fillLoginPage(" ", " ");
        login.submitForm();

        soft.assertEquals(login.DisplayErrorMSg(),"Username is required");
    }

}
