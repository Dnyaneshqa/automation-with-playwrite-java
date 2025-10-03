package com.qaautomation;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

public class Playwrite3GetTextScenario {

    public static void main(String[] args){

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context = browser.newContext();
        Page page = browser.newPage();
        page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        page.locator("[name='username']").fill("Admin");
        page.locator("[name='password']").fill("admin123");

        String loginText = page.locator("h5:has-text('Login')").textContent();
        System.out.println(loginText);
        page.locator("button:has-text('Login')").click();
        page.waitForSelector("h6.oxd-text--h6");
        String dashboardText = page.locator("h6.oxd-text--h6").innerText();
        System.out.println(dashboardText);

        Page iframePage = context.newPage();
        iframePage.navigate("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe",new Page.NavigateOptions().setWaitUntil(WaitUntilState.LOAD));

        String iframeText = iframePage.frameLocator("#iframeResult")
                        .frameLocator("iframe")
                        .locator("h1")
                                .innerText();
        System.out.println(iframeText);

        browser.close();

    }
}

//textContent()
//click()
//fill()
