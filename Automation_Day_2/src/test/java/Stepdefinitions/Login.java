package Stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import hooks.Hooks;

public class Login {
    ChromeDriver driver = new ChromeDriver();

    @Given("User exist in login page")
    public void OpenURL() {

        Hooks.driver.get("https://www.saucedemo.com/");
    }

    @When("Customer enter username {string} and password {string}")
    public void VerifyLogin(String username,String password){
        LoginPage login = new LoginPage(Hooks.driver);

        login.fillLoginPage(username,password);
        login.submitForm();

    }

    @Then("User Already Loggined")
    public void EndScenario(){

        System.out.println("User Already Loggined");
        driver.quit();

    }

}
