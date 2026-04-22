package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    private final By jsAlert = By.xpath("//button[text()='Click for JS Alert']");
    private final By jsConfirm = By.xpath("//button[text()='Click for JS Confirm']");
    private final By jsPrompt = By.xpath("//button[text()='Click for JS Prompt']");
    private final By result = By.id("result");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("base.url") + "/javascript_alerts");
    }

    public void clickJSAlert() {
        waitForElementClickable(jsAlert);
        driver.findElement(jsAlert).click();
    }

    public void clickJSConfirm() {
        waitForElementClickable(jsConfirm);
        driver.findElement(jsConfirm).click();
    }

    public void clickJSPrompt(String text) {
        waitForElementClickable(jsPrompt);
        driver.findElement(jsPrompt).click();
        handleAlert("accept", text);
    }

    public String getResult() {
        waitForElementVisible(result);
        return driver.findElement(result).getText();
    }
}