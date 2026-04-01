package com.karanverma.automation.seleniumweb_automation_suite;


import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.karanverma.automation.base.WebBrowserInitialisation;

import io.qameta.allure.Step;

public class testLoginIntoWebApp extends WebBrowserInitialisation {

   @BeforeClass
   public void setup() {
	   launchBrowser(Browser.EDGECHROMIUM);
   }

    @Test(priority = 1, description = "Test whether browser is redirecting to the expected url or not")
    @Step("Test whether browser is redirecting to the expected url or not")
    public void verifyTitle() {
    	String url = "https://www.google.com";
        driver.get(url);
        String title = driver.getTitle();
        Assert.assertEquals(title, "Google");
    }

    @AfterClass
    public void tearDown() {
        endDriverInstance();
    }

}
