package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage {

    static WebDriver driver;

    static By username_id = By.id("login-email");
    static By password_id = By.id("login-password");
    static By loginButton_name = By.name("loginSubmit");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public static void enterUsername(String username) {
        driver.findElement(username_id).sendKeys(username);
    }

    public static void enterPassword(String password) {
        driver.findElement(password_id).sendKeys(password);
    }

    public static void loginButton() {
        driver.findElement(loginButton_name).click();
    }

    public void clickSubmitButton() {
    }
}




