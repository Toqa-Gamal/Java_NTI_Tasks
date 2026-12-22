package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage extends BasePage {

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "div.contact-form h2.title")
    private WebElement getInTouchHeader;

    @FindBy(css = "input[data-qa='name']")
    private WebElement nameField;

    @FindBy(css = "input[data-qa='email']")
    private WebElement emailField;

    @FindBy(css = "input[data-qa='subject']")
    private WebElement subjectField;

    @FindBy(css = "textarea[data-qa='message']")
    private WebElement messageField;

    @FindBy(css = "input[name='upload_file']")
    private WebElement uploadFileInput;

    @FindBy(css = "input[data-qa='submit-button']")
    private WebElement submitButton;

    @FindBy(css = "div.status.alert-success")
    private WebElement successMessage;

    @FindBy(css = "#form-section a.btn-success")
    private WebElement homeButton;

    public String getGetInTouchHeader() {
        return getText(getInTouchHeader);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        type(nameField, name);
        type(emailField, email);
        type(subjectField, subject);
        type(messageField, message);
    }

    public void uploadFile(String filePath) {
        uploadFile(uploadFileInput, filePath);
    }

    public void clickSubmit() {
        myClick(submitButton);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public void clickHome() {
        myClick(homeButton);
    }
}