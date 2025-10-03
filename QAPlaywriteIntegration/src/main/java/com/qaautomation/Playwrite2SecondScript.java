package com.qaautomation;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Playwrite2SecondScript {

    public static void main(String[] args){

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        page.setViewportSize(1920, 1080);
        System.out.print("Page title: "+page.title());

//        System.out.println(page.locator("text=Login").isEnabled());
//        page.locator("button:has-text('Logi')").first().click();
        page.locator("[name='username']").fill("Admin");
        page.locator("[name='password']").fill("admin123");
        System.out.println(page.locator("button:has-text('Login')").isEnabled());
        page.locator("button:has-text('Login')").click();
        System.out.println("clicked on Login button");

//        page.close();
//        browser.close();

    }
}

//fill()
//click()
