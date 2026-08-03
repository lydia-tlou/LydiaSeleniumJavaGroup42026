package utils;

import org.openqa.selenium.WebDriver;
import pages.DashboardPage;
import pages.HomePage;
import pages.LoginPage;


public class Base {

    static final BrowserFactory factory = new BrowserFactory();

    public static final WebDriver driver = BrowserFactory.launchBrowser("edge", "https://ndosisimplifiedautomation.vercel.app/");

    public HomePage homePage = new HomePage(driver);

    public LoginPage loginPage = new LoginPage(driver);

    public DashboardPage dashboardPage = new DashboardPage(driver);


}




