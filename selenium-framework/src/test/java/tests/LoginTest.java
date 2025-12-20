package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import base.BaseTest;


public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginPage loginPage = new LoginPage(driver, wait);
        test.info("Logging in with valid credentials");

        loginPage.login("Admin", "admin123");

        By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));

        Assert.assertTrue(driver.findElement(dashboardHeader).isDisplayed(),
                "Dashboard not visible after login");
    }
    
    @Test
    public void invalidPasswordLoginTest() {
        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.login("Admin", "wrong123");

        By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));

        Assert.assertTrue(driver.findElement(errorMsg).isDisplayed(),
                "Error message not shown for invalid login");
    }

    @Test
    public void emptyCredentialsLoginTest() {
        LoginPage loginPage = new LoginPage(driver, wait);

        loginPage.clickLoginOnly();   
        By requiredFieldError = By.xpath("//span[text()='Required']");


        wait.until(ExpectedConditions.visibilityOfElementLocated(requiredFieldError));

        Assert.assertTrue(driver.findElement(requiredFieldError).isDisplayed(),
                "Validation error not shown for empty credentials");
    }

}
