package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
    public void verify_loginDDT(String email, String pwd, String exp) {

        logger.info("*** Starting TC003_LoginDDT ***" );
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clicklogin();

            //Login Page
            LoginPage lp = new LoginPage(driver);
            lp.setTxtEmailAddress(email);
            lp.setTxtPassword(pwd);
            lp.clickLogin();

            //MyAccount
            MyAccountPage myacc = new MyAccountPage(driver);
            boolean targetPage = myacc.isMyAccountPageExists();

            if (exp.equalsIgnoreCase("Valid")) {
                if (targetPage) {
                    myacc.clickLogout();
                    Assert.assertTrue(true);
                } else {
                    Assert.fail();
                }
            }

            if (exp.equalsIgnoreCase("Invalid")) {
                if (targetPage) {
                    myacc.clickLogout();
                    Assert.fail();
                } else {
                    Assert.assertTrue(true);
                }
            }
        } catch (Exception e) {
            Assert.fail();
        }
        logger.info("*** Finished TC003_LoginDDT ***");
    }
}
