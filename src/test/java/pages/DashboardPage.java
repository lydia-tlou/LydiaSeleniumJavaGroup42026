package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


public class DashboardPage {
    WebDriver driver;

    @FindBy(xpath = "//h2")
    WebElement welcomePage_xpath;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public void verifyDashboardContent() {
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOf(welcomePage_xpath));
        Assert.assertTrue(welcomePage_xpath.isDisplayed());


    }

    }


//driver.findElement((By) welcomePage_xpath).isDisplayed();


