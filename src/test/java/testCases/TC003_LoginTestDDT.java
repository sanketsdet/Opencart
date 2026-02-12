package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginTestDDT extends BaseClass {


    @Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups = {"DataDriven"})
    public void LoginDDT(String email, String pwd, String exp) throws InterruptedException{

        logger.info("Starting TC003_LoginTestDDT with email: " + email + " password: " + pwd + " expected: " + exp);
        try {
        
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        hp.clickLogin();

        LoginPage lp = new LoginPage(driver);
        lp.setEmail(email);
        lp.setPassword(pwd);
        lp.clickLogin();

        Thread.sleep(3000); // Wait for page to load after login

        MyAccountPage myAcc = new MyAccountPage(driver);
        boolean targetPage = myAcc.isMyAccontPageExist();
        
        logger.info("My Account Page Exists: " + targetPage + " for email: " + email);

        if(exp.equalsIgnoreCase("Valid")){
            if(targetPage==true){
                logger.info("Valid login successful for: " + email);
                myAcc.clickLogoutLink();
                Assert.assertTrue(true);
            }else{
                logger.info("Valid login FAILED for: " + email);
                Assert.assertTrue(false, "My Account page not found for valid credentials");
            }      
        }

        if(exp.equalsIgnoreCase("Invalid")){
            if(targetPage==true){
                logger.info("Invalid login was NOT blocked for: " + email);
                myAcc.clickLogoutLink();
                Assert.assertTrue(false, "Invalid login should not succeed");
            }else{
                logger.info("Invalid login was properly blocked for: " + email);
                Assert.assertTrue(true);
            }      
        }
    

    } catch (Exception e) {
            Assert.fail();
        }

        Thread.sleep(3000);

        logger.info("Finished TC003_LoginTestDDT");

    }
}
