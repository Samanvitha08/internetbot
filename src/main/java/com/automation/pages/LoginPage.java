package com.automation.pages;

import com.automation.base.BasePage;
import com.automation.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");
    private final By logoutLink = By.linkText("Logout");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(ConfigReader.getProperty("base.url") + "/login");
    }

    public void login(String username, String password) {
        waitForElementVisible(usernameField);
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        waitForElementClickable(loginButton);
        driver.findElement(loginButton).click();
    }

    public String getFlashMessage() {
        waitForElementVisible(flashMessage);
        return driver.findElement(flashMessage).getText().trim();
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElements(logoutLink).size() > 0;
    }

    
    public void logout() {
        waitForElementClickable(logoutLink);
        driver.findElement(logoutLink).click();
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("/login");
    }
}