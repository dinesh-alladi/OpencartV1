package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups = {"Sanity","Master"})
    public void verify_login() {

        logger.info("*** verifying TC002_LoginTest ***");

        try {
            //Home Page
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clicklogin();

            //Login Page
            LoginPage lp = new LoginPage(driver);
            lp.setTxtEmailAddress(p.getProperty("email"));
            lp.setTxtPassword(p.getProperty("password"));
            lp.clickLogin();

            //MyAccount
            MyAccountPage myacc = new MyAccountPage(driver);
            boolean targetPage = myacc.isMyAccountPageExists();

            Assert.assertTrue(targetPage, "Login Failed");
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }

        logger.info("**** Finished TC002_LoginTest ****");
    }
}
