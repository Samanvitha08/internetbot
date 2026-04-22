package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicPage extends BasePage {

    private final By startBtn = By.cssSelector("#start button");
    private final By finishText = By.id("finish");

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public void openDynamicLoading() {
        driver.get(ConfigReader.getProperty("base.url") + "/dynamic_loading/2");
    }

    public void openDisappearingElements() {
        driver.get(ConfigReader.getProperty("base.url") + "/disappearing_elements");
    }

    public void clickStart() {
        waitForElementClickable(startBtn);
        driver.findElement(startBtn).click();
    }

    public String getLoadedText() {
        waitForElementVisible(finishText);
        return driver.findElement(finishText).getText();
    }

    public boolean isPortfolioLinkPresent() {
        return !driver.findElements(By.xpath("//a[contains(text(),'Portfolio')]")).isEmpty();
    }
}