package org.example;

import junit.framework.TestCase;
import junit.framework.TestSuite;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.File;
import java.security.Key;
import java.sql.SQLOutput;

/**
 * Unit test for simple App.
 **/
public class AppTest {

    WebDriver driver;

    @Test
    public void login() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String S = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[1]/div[2]/div")).getText();
        System.out.println(S);

        System.out.println(driver.getTitle());

        driver.quit();


    }

    @Test
    public void INVALID_LOGIN() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys(" ");
        driver.findElement(By.id("password")).sendKeys(" FFEWF");
        driver.findElement(By.id("login-button")).click();

        driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3")).isDisplayed();

        driver.quit();


    }
    @Test
    public void Verify_Hands_On_Selenium_WebDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.get("https://bonigarcia.dev/selenium-webdriver-java/web-form.html");
        WebElement Text_ip =  driver.findElement(By.id("my-text-id"));
        Text_ip.sendKeys("toqa");
        WebElement password_ip =  driver.findElement(By.cssSelector("input[name=\"my-password\"]"));
        password_ip.sendKeys("12345");
        WebElement Textarea_ip =  driver.findElement(By.cssSelector("textarea[name=\"my-textarea\"]"));
        Textarea_ip.sendKeys("weggv4n5yg4c7xheugwvhyerfyxbz24327c5n");


        WebElement Disabled_ip =  driver.findElement(By.cssSelector("input[name=\"my-disabled\"]"));
        if (Disabled_ip.isEnabled()){
            System.out.println("this Text must be disable");
        }
        else{
            System.out.println("Done Disabled Text");
        }
        WebElement Readonly_ip =  driver.findElement(By.cssSelector("input[name=\"my-readonly\"]"));
        String S =Readonly_ip.getText();

        if (( S != "Readonly input") || Readonly_ip.isEnabled() ){
            System.out.println("this input is for Readonly");
        }
        else{
            System.out.println("Done Readonly input");
        }

        WebElement Dropdown_select =  driver.findElement(By.cssSelector("select[name=\"my-select\"]"));
        Select Drop_Select = new Select(Dropdown_select);

        Drop_Select.selectByVisibleText("One");

        WebElement Dropdown_datalist =  driver.findElement(By.cssSelector("input[name=\"my-datalist\"] "));
        Dropdown_datalist.sendKeys("New York");

        WebElement  File_input=  driver.findElement(By.cssSelector("input[name=\"my-file\"]"));
        File_input.sendKeys("C:\\Users\\L125-PC0\\Desktop\\api.xlsx");


        WebElement Checked_checkbox =  driver.findElement(By.id("my-check-1"));
        WebElement Default_checkbox =  driver.findElement(By.id("my-check-2"));

        if (!Checked_checkbox.isSelected() ) {
            Checked_checkbox.click();
        }
        if (!Default_checkbox.isSelected() ) {
            Default_checkbox.click();
        }

        WebElement Checked_radio =  driver.findElement(By.id("my-radio-1"));
        WebElement Default_radio =  driver.findElement(By.id("my-radio-2"));

        if (!Checked_radio.isSelected()) {
            Checked_radio.click();
        }
        if (!Default_radio.isSelected()) {
            Default_radio.click();
        }

        if (Checked_radio.isSelected() && !Default_radio.isSelected()) {
            System.out.println("Radio button validation passed");
        }


        WebElement Color_picker =  driver.findElement(By.cssSelector("input[class=\"form-control form-control-color\"]"));
        Color_picker.sendKeys("#ff0003");

        WebElement Date_picker =  driver.findElement(By.cssSelector("input[name=\"my-date\"] "));
        Date_picker.sendKeys("12/24/2026");


        WebElement Example_range =  driver.findElement(By.cssSelector("input[class=\"form-range\"]"));
        Example_range.sendKeys(Keys.ARROW_RIGHT);
        Example_range.sendKeys(Keys.ARROW_RIGHT);
        Example_range.sendKeys(Keys.ARROW_LEFT);


        WebElement submit =  driver.findElement(By.cssSelector("button[class=\"btn btn-outline-primary mt-3\"]"));

        //submit.click();


    }

}
