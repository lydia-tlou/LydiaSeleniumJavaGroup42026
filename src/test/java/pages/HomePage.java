package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
        static WebDriver driver;

        static By homeScreen_xpath = By.xpath("//button[@class='nav-item active']/span[contains(text(),'Home')]");
        static By mainLoginButton_xpath = By.xpath("//div[@class='nav-user-section']/button/span[contains(text(),'Login')]");

        public HomePage(WebDriver driver){
            this.driver = driver;
        }



        public static void verifyHomeScreenContent() {
            System.out.println("HomePage driver = " + driver);
            driver.findElement(homeScreen_xpath).isDisplayed();

        }


        public static void clickMainLoginButton(){
            driver.findElement(mainLoginButton_xpath).click();

        }





    }
