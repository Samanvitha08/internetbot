package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadPage extends BasePage {

    private final By chooseFile = By.id("file-upload");
    private final By uploadBtn = By.id("file-submit");
    private final By uploadedFile = By.id("uploaded-files");
    private final By uploadInput = By.id("file-upload");
    

    public UploadPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("base.url") + "/upload");
    }

    public void uploadFile(String filePath) {
        waitForElementVisible(chooseFile);
        driver.findElement(chooseFile).sendKeys(filePath);
        waitForElementClickable(uploadBtn);
        driver.findElement(uploadBtn).click();
    }

    public String getUploadedFileName() {
        waitForElementVisible(uploadedFile);
        return driver.findElement(uploadedFile).getText().trim();
    }
    public boolean isUploadFieldVisible() {
        return driver.findElement(uploadInput).isDisplayed();
    }

    public boolean isUploadButtonVisible() {
        return driver.findElement(uploadBtn).isDisplayed();
    }
}