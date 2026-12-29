
package com.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AppTest {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

   @BeforeEach
    void setUp() {

        // Initialize Playwright.
        playwright = Playwright.create();

        // Launch Chromium in visible mode for classroom demonstrations.
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false)
            .setSlowMo(2000) // Make a two-second delay between Playwright operations.
        );

        // Create an isolated browser session.
        context = browser.newContext();

        // Open a new browser tab.
        page = context.newPage();

        // Navigate to SauceDemo before interacting with its elements.
        page.navigate("https://www.saucedemo.com/");
    }

    @Order(1)
@Test
 void loginUsingCssAndXPath() {

        System.out.println("\n========== TEST 1: SUCCESSFUL LOGIN ==========");

        // 1. CSS selector: # means we are locating an element by its ID.
        System.out.println("STEP 1: Entering the username...");

        page.locator("#user-name")
            .fill("standard_user");

        // fill() enters text into an input field.
        System.out.println("Username entered successfully.");

        // 2. XPath selector: Locate the password input using its ID attribute.
        System.out.println("STEP 2: Entering the password...");

        page.locator("//input[@id='password']")
            .fill("secret_sauce");

        // Equivalent CSS selector:
        // page.locator("#password").fill("secret_sauce");

        System.out.println("Password entered successfully.");

        // 3. CSS selector: Locate and click the login button.
        System.out.println("STEP 3: Clicking the Login button...");

        page.locator("#login-button")
            .click();

        // click() simulates a user's mouse click.
        System.out.println("Login button clicked.");

        // 4. Verify the Products heading using a Playwright web-first assertion.
        // Playwright automatically retries until the assertion passes
        // or its assertion timeout is reached.
        System.out.println("STEP 4: Verifying the Products heading...");

        PlaywrightAssertions
            .assertThat(page.locator(".title"))
            .hasText("Products");

        System.out.println("Products heading verified successfully.");

        // 5. Verify that login redirected us to the inventory page.
        // assertEquals is a standard JUnit assertion, not a Playwright assertion.
        System.out.println("STEP 5: Verifying the destination URL...");

        assertEquals(
            "https://www.saucedemo.com/inventory.html",
            page.url()
        );

        System.out.println("Inventory URL verified successfully.");

        // Allow students to observe the final browser state.
        System.out.println("STEP 6: Keeping the browser open for observation...");
        page.waitForTimeout(3000);

        System.out.println("RESULT: TEST 1 PASSED!");
        System.out.println("==============================================\n");
    }

    
@Order(2)
@Test
 void invalidLoginShowsError() {

        System.out.println("\n========== TEST 1: InValid LOGIN ==========");

        // 1. CSS selector: # means we are locating an element by its ID.
        System.out.println("STEP 1: Entering the username...");

        page.locator("#user-name")
            .fill("standard_user");

        // fill() enters text into an input field.
        System.out.println("Username entered successfully.");

        // 2. XPath selector: Locate the password input using its ID attribute.
        System.out.println("STEP 2: Entering the password...");

        page.locator("//input[@id='password']")
            .fill("wrong_password");

        System.out.println("Entered a Wrong Password.");

        // 3. CSS selector: Locate and click the login button.
        System.out.println("STEP 3: Clicking the Login button...");

        page.locator("#login-button")
            .click();

        // click() simulates a user's mouse click.
        System.out.println("Login button clicked.");


        // 4. CSS selector: Locate and show the Error msg .
        assertThat(page.locator("h3[data-test=\"error\"]")).isVisible();

        assertThat(page.locator("h3[data-test=\"error\"]"))
        .containsText("Epic sadface: Username and password do not match any user in this service"); 

        //5. Verify that Error Msg appear .
        System.out.println("STEP 4: Error MSG Appear....");

        // 6. Verify that login redirected us to the inventory page.
        // assertEquals is a standard JUnit assertion, not a Playwright assertion.
        System.out.println("STEP 5: Verifying the destination URL...");

        assertEquals(
            "https://www.saucedemo.com/",
            page.url()
        ); 
   

        System.out.println("RESULT: TEST 2 PASSED!");
        System.out.println("==============================================\n");
    }



    // Executes after EVERY @Test method.
    // Its responsibility is to release browser resources.
    @AfterEach
    void tearDown() {

        // Close the browser context first.
        if (context != null) {
            context.close();
        }

        // Close the browser process.
        if (browser != null) {
            browser.close();
        }

        // Close Playwright last.
        if (playwright != null) {
            playwright.close();
        }
    }

}