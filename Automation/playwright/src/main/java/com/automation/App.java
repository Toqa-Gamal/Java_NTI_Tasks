
package com.automation;

import com.microsoft.playwright.*;

public class App {

    public static void main(String[] args) {

        try (Playwright playwright = Playwright.create()) {

            Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                    .setHeadless(false)
            );

            try {
                BrowserContext context = browser.newContext();

                try {
                    Page page = context.newPage();

                    page.navigate("https://www.saucedemo.com/");

                    System.out.println("Page title: " + page.title());
                    System.out.println("Current URL: " + page.url());

                } finally {
                    context.close();
                }

            } finally {
                browser.close();
            }
        }
    }
}
