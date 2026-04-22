package com.automation.base;

import com.automation.utils.ConfigReader;   
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(
                Integer.parseInt(ConfigReader.getProperty("timeout"))));
    }

    public void waitForElementVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void waitForElementClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void handleAlert(String action, String promptText) {
        var alert = wait.until(ExpectedConditions.alertIsPresent());
        if (promptText != null) {
            alert.sendKeys(promptText);
        }
        if (action.equalsIgnoreCase("accept")) {
            alert.accept();
        } else {
            alert.dismiss();
        }
    }
}