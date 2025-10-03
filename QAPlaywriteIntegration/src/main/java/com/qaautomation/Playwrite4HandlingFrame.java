package com.qaautomation;

import com.microsoft.playwright.*;

public class Playwrite4HandlingFrame {

    public static void main(String[] args){
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        Page page = browser.newPage();
        page.navigate("https://demoqa.com/frames");
        System.out.println("Current url: "+page.url());
        System.out.println("Title of page: "+page.title());


//        Frame frame1 = page.frame("frame1");
//        String frame1Text1 = frame1.locator("#sampleHeading").innerText();
//        System.out.println("Frame-1 text: "+frame1Text1);
//
//        Frame frame2 = page.frame("frame2");
//        String frame2Text = frame2.locator("#sampleHeading").innerText();
//        System.out.println("Frame-2 text: "+frame2Text);
        String frame1Text1 = page.frameLocator("#frame1")
                        .locator("#sampleHeading")
                        .innerText();
        System.out.println("Frame-1 text: "+frame1Text1);

        String frame2Text = page.frameLocator("#frame2")
                        .locator("#sampleHeading")
                                .innerText();
        System.out.println("Frame-2 text: "+frame2Text);


        browser.close();


    }
}
