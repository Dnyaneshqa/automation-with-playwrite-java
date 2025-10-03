package com.qaautomation;

import com.microsoft.playwright.*;

public class Playwrite5TextboxHandling {

    public static void main(String[] args){

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.setViewportSize(1920, 1080);
        page.navigate("https://demoqa.com/text-box");

        System.out.println("Page title: "+page.title());

        //username:
        page.locator("#userName").fill("This playwrite test user");
        page.locator("#userName").clear();
        page.locator("#userName").fill("This playwrite test user");
//        page.pause();

        //email id:
        page.locator("#userEmail").fill("automation@yopmail.com");
        page.locator("#userEmail").clear();
        page.locator("#userEmail").fill("automation@yopmail.com");

        //Current Address:
        String currentAddress = "H1 N1 street down 56, road no.6, haven colony,Mumbai";
        page.locator("#currentAddress").fill(currentAddress);
        page.locator("#currentAddress").clear();
        page.locator("#currentAddress").fill(currentAddress);


        //Permanent Address:
        String permanentAddress = "H1 N1 street down 56, road no.6, haven colony,Mumbai";
        page.locator("#permanentAddress").fill(permanentAddress);
        page.locator("#permanentAddress").clear();
        page.locator("#permanentAddress").fill(permanentAddress);

        //Click on submit button
//        System.out.println(page.locator("button:has-text('submit')").isEnabled());
        Locator btn = page.locator("button:has-text('submit')");
        boolean isEnableBtn = btn.isEnabled();
        System.out.println(isEnableBtn);
        page.locator("button:has-text('submit')").click();
        System.out.println("clicked on submit button");

        browser.close();


    }
}
