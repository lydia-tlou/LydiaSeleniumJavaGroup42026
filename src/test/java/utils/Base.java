package utils;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import pages.DashboardPage;
import pages.HomePage;
import pages.LoginPage;


public class Base {

    static final BrowserFactory factory = new BrowserFactory();

    public static WebDriver driver;

    public  HomePage homePage;
    public  LoginPage loginPage;
    public  DashboardPage dashboardPage;


    @BeforeClass
    public void setUpBrowser() {
        driver = BrowserFactory.launchBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");

         homePage = new HomePage(driver);
         loginPage = new LoginPage(driver);
         dashboardPage = new DashboardPage(driver);

    }


}




