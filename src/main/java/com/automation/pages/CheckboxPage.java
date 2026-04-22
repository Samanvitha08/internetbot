package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CheckboxPage extends BasePage {

    private final By checkboxes = By.cssSelector("input[type='checkbox']");

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("base.url") + "/checkboxes");
    }

    public void toggleCheckbox(int index) {
        List<WebElement> boxes = driver.findElements(checkboxes);
        waitForElementVisible(checkboxes);
        boxes.get(index).click();
    }

    public boolean isChecked(int index) {
        List<WebElement> boxes = driver.findElements(checkboxes);
        return boxes.get(index).isSelected();
    }
}