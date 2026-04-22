package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {
    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("base.url") + "/dropdown");
        waitForElementVisible(dropdown);   
    }

    public void selectOptionByVisibleText(String text) {
        waitForElementVisible(dropdown);
        new Select(driver.findElement(dropdown)).selectByVisibleText(text);
    }

    public String getSelectedOption() {
        waitForElementVisible(dropdown);
        return new Select(driver.findElement(dropdown)).getFirstSelectedOption().getText().trim();
    }

    public int getOptionCount() {
        waitForElementVisible(dropdown);
        return new Select(driver.findElement(dropdown)).getOptions().size();
    }
}