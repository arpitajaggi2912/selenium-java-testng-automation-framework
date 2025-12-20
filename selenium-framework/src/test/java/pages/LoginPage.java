package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    By username = By.name("username");
    By password = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;

        
        wait.until(ExpectedConditions.visibilityOfElementLocated(username));
    }

    

    public void login(String user, String pass) {
        if (!user.isEmpty()) {
            driver.findElement(username).sendKeys(user);
        }
        if (!pass.isEmpty()) {
            driver.findElement(password).sendKeys(pass);
        }
        driver.findElement(loginButton).click();
    }

    public void clickLoginOnly() {
        driver.findElement(loginButton).click();
    }
}
