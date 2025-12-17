package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

    	LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("Admin", "admin123");

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"),
                "Login failed – Dashboard not loaded");
    }
}

