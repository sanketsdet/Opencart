package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {


    @Test(groups = {"Regression", "Master"})
    public void verifyAccountRegistration() {

        logger.info("Starting TC001_");

        try {
            
        HomePage hp = new HomePage(driver);
        hp.clickMyAccount();
        logger.info("Clicked on My Account link");
        hp.clickRegister();
        logger.info("Clicked on Register link");

        AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

        logger.info("Providing Customer Details");
        regpage.setFirstName(generateRandomString().toUpperCase());
        regpage.setLastName(generateRandomString());
        regpage.setEmail("john.doe" + generateRandomString() + "@gmail.com");
        regpage.setTelephone(generateRandomNumber());


        logger.info("Validating Expected Message");
        String password = generateRandomAlphaNumeric();
        regpage.setPassword(password);
        regpage.setConfirmPassword(password);

        regpage.setPrivacyPolicy();
        regpage.clickContinue();
        String confmsg = regpage.getConfirmationMsg();

        System.out.println("Confirmation message received: " + confmsg);
        
        Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Account registration failed");
        } catch (Exception e) {
            logger.error("Test Failed...");
            logger.debug("Debug Logs...");
            Assert.fail();
            
        }

        logger.info("Finished TC001_");
    }
    
}
