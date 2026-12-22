package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestCasesPage extends BasePage {

    public TestCasesPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h2.title.text-center b")
    private WebElement pageHeader;

    public String getPageHeader() {
        return getText(pageHeader);
    }
}