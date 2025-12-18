package tests;

import java.lang.reflect.Method;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;
import pages.LoginPage;
import utils.ExtentManager;
import utils.ScreenshotUtil;




public class LoginTest extends BaseTest {

    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setupReport() {
        extent = ExtentManager.getExtentReport();
    }

    @BeforeMethod
    public void startTest(Method method) {
        test = extent.createTest(method.getName());
    }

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

    @AfterMethod
    public void captureFailureScreenshot(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            String path = ScreenshotUtil.captureScreenshot(driver, result.getName());
            test.fail(result.getThrowable())
                .addScreenCaptureFromPath(path);
        }
    }

    @AfterClass
    public void tearDownReport() {
        extent.flush();
    }
}
