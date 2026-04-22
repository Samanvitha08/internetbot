package com.automation.tests;

import com.automation.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AuthenticationTests extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {"tomsmith", "SuperSecretPassword!", true, "secure area"},  
                {"invaliduser", "invalidpass", false, "Your username is invalid!"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testFormAuthentication(String user, String pass, boolean shouldPass, String expectedText) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        loginPage.login(user, pass);

        if (shouldPass) {
            
            Assert.assertTrue(loginPage.isLogoutButtonVisible(),
                    "Logout button should be visible after successful login");

          
            Assert.assertTrue(loginPage.getFlashMessage().toLowerCase().contains(expectedText.toLowerCase()),
                    "Success message mismatch");
        } else {
          
            Assert.assertTrue(loginPage.getFlashMessage().contains(expectedText),
                    "Error message mismatch");
        }
    }
    @Test
    public void testLogout() {
        LoginPage login = new LoginPage(driver);
        login.open();
        login.login("tomsmith", "SuperSecretPassword!");

        login.logout();

        Assert.assertTrue(login.isLoginPageDisplayed(),
                "User should be redirected to login page after logout");
    }
}