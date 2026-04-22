package com.automation.tests;

import com.automation.pages.AlertPage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlertsTests extends BaseTest {

    @Test
    public void testJSAlert() {
        AlertPage alertPage = new AlertPage(driver);
        alertPage.open();
        alertPage.clickJSAlert();
        alertPage.handleAlert("accept", null);
        
        
        alertPage.waitForElementVisible(By.id("result"));
        Assert.assertTrue(alertPage.getResult().contains("You successfully clicked an alert"),
                "JS Alert result mismatch");
    }

    @Test
    public void testJSConfirmDismiss() {
        AlertPage alertPage = new AlertPage(driver);
        alertPage.open();
        alertPage.clickJSConfirm();
        alertPage.handleAlert("dismiss", null);
        Assert.assertTrue(alertPage.getResult().contains("You clicked: Cancel"),
                "JS Confirm dismiss result mismatch");
    }

    @Test
    public void testJSPrompt() {
        AlertPage alertPage = new AlertPage(driver);
        alertPage.open();
        alertPage.clickJSPrompt("Hello");   
        Assert.assertTrue(alertPage.getResult().contains("You entered: Hello"),
                "JS Prompt text not reflected in result");
    }
    @Test
    public void testAlertResultResets() {
        AlertPage alertPage = new AlertPage(driver);
        alertPage.open();
    
        alertPage.clickJSAlert();
        alertPage.handleAlert("accept", null);
        String firstResult = alertPage.getResult();

        
        alertPage.clickJSConfirm();
        alertPage.handleAlert("dismiss", null);
        String secondResult = alertPage.getResult();

        Assert.assertNotEquals(firstResult, secondResult,
                "Result text should change for different alerts");
    }
}