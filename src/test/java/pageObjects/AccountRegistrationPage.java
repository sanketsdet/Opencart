package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
    
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//*[@name='firstname']")
    WebElement txtFirstName;

    @FindBy(xpath = "//*[@name='lastname']")
    WebElement txtLastName;

    @FindBy(xpath = "//*[@name='email']")
    WebElement txtEmail;

    @FindBy(xpath = "//*[@name='telephone']")
    WebElement txtTelephone;

    @FindBy(xpath = "//*[@name='password']")
    WebElement txtPassword;

    @FindBy(xpath = "//*[@name='confirm']")
    WebElement txtConfirmPassword;

    @FindBy(xpath = "//*[@name='agree']")
    WebElement chkdPolicy;

    @FindBy(xpath = "//*[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//*[@id='content']/h1")
    WebElement msgConfirmation;


    public void setFirstName(String fname) {
        txtFirstName.sendKeys(fname);
    }

    public void setLastName(String lname) {
        txtLastName.sendKeys(lname);
    }

    public void setEmail(String email) {
        txtEmail.sendKeys(email);
    }

    public void setTelephone(String telephone) {
        txtTelephone.sendKeys(telephone);
    }

    public void setPassword(String password) {
        txtPassword.sendKeys(password);
    }

    public void setConfirmPassword(String password) {
        txtConfirmPassword.sendKeys(password);
    }

    public void setPrivacyPolicy() {
        chkdPolicy.click();
    }

    public void clickContinue() {
        btnContinue.click();
    }

    public String getConfirmationMsg() {
        try {
            return msgConfirmation.getText();
        } catch (Exception e) {
            return e.getMessage();
        }
    }




}
