package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelUtil;

public class LoginTest extends BaseTest {

    
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return ExcelUtil.getTestData("LoginData");
    }

    
    @Test(dataProvider = "loginData", alwaysRun = true)
    public void loginTest(String username, String password, String expectedResult) {


        LoginPage loginPage = new LoginPage(driver, wait);
        test.info("Executing login test with Excel data");

        loginPage.login(username, password);

        if (expectedResult.equalsIgnoreCase("success")) {

            By dashboard = By.xpath("//h6[text()='Dashboard']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboard));
            By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");

            wait.until(ExpectedConditions.presenceOfElementLocated(dashboardHeader));
            wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardHeader));

            Assert.assertTrue(driver.findElement(dashboardHeader).isDisplayed(),
                    "Dashboard not visible after login");
            
            driver.navigate().refresh();


        } else if (expectedResult.equalsIgnoreCase("failure")) {

            By errorMsg = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMsg));
            Assert.assertTrue(driver.findElement(errorMsg).isDisplayed(),
                    "Error message not displayed");

        } else if (expectedResult.equalsIgnoreCase("required")) {

            By required = By.xpath("//span[text()='Required']");
            wait.until(ExpectedConditions.visibilityOfElementLocated(required));
            Assert.assertTrue(driver.findElement(required).isDisplayed(),
                    "Required validation not displayed");
        }
    }
}
