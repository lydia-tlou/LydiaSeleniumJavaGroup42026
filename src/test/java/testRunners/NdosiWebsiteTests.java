package testRunners;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.HomePage;
import pages.LoginPage;
import testdata.ReadFromDataBase;
import utils.Base;




public class NdosiWebsiteTests extends Base {


    @BeforeClass
    public void setup(){
        ReadFromDataBase.dbConnection();

    }

    @Test(priority = 1)
    public void verifyHomeContentTest(){
        homePage.verifyHomeScreenContent();

    }

    @Test(priority = 2)
    public void submitLoginDetailsTest(){
        homePage.clickMainLoginButton();
        loginPage.enterUsername(ReadFromDataBase.getUsername);
        loginPage.enterPassword(ReadFromDataBase.getPassword);
        loginPage.loginButton();
    }

    @Test(dependsOnMethods = "submitLoginDetailsTest")
    public void verifyLoginFlowIsSuccessfulTest(){
        dashboardPage.verifyDashboardContent();
    }


    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }


}


