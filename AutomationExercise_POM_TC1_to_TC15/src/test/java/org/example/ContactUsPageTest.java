package org.example;

import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ContactUsPageTest extends BaseTest {

    // TC6: Contact Us Form
    @Test
    public void submitContactUsForm() throws IOException {
        HomePage home = new HomePage(driver);
        ContactUsPage contact = new ContactUsPage(driver);


        // How to upload file from resources:

        String filePath = new File("src/test/resources/upload.txt").getAbsolutePath();


        soft.assertTrue(home.isHomePageVisible(), "Home page is not visible");
        home.clickContactUs();
        soft.assertTrue(contact.getGetInTouchHeader().equalsIgnoreCase("Get In Touch"));
        contact.fillContactForm(name, generateEmail(), "Test Subject", "This is a test message");

        contact.uploadFile(filePath);

        contact.clickSubmit();
        contact.acceptAlert();

        soft.assertEquals(contact.getSuccessMessage(),
                "Success! Your details have been submitted successfully.");

        contact.clickHome();
        soft.assertTrue(home.isHomePageVisible(), "User is not back on home page");
    }
}