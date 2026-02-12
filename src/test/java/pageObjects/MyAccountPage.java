package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class MyAccountPage extends BasePage {
    
    WebDriver driver;

    public MyAccountPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @FindBy(xpath = "(//*[@id='content']/h2)[1]")
    WebElement myAccountInfo;

    @FindBy(xpath = "(//*[text()='Logout'])[2]")
    WebElement logoutLink;

    public boolean isMyAccontPageExist() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(myAccountInfo));
            return myAccountInfo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogoutLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }

}
