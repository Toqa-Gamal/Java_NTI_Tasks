package org.example;

import org.testng.annotations.Test;

public class TestCasesPageTest extends BaseTest {

    // TC7: Verify Test Cases Page
    @Test
    public void verifyTestCasesPage() {
        HomePage home = new HomePage(driver);
        TestCasesPage testCases = new TestCasesPage(driver);

        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickTestCases();

        soft.assertTrue(driver.getCurrentUrl().contains("test_cases"), "User is not on test cases page");
        soft.assertTrue(testCases.getPageHeader().equalsIgnoreCase("Test Cases"));
    }
}
