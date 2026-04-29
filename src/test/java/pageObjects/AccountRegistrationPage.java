package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AccountRegistrationPage extends BasePage{
    WebDriver driver;

    public AccountRegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(id="input-firstname")
    WebElement txtFirstname;

    @FindBy(id="input-lastname")
    WebElement txtLastname;

    @FindBy(id="input-email")
    WebElement txtEmail;

    @FindBy(id="input-telephone")
    WebElement txtTelephone;

    @FindBy(id="input-password")
    WebElement txtPassword;

    @FindBy(id="input-confirm")
    WebElement txtConfirmPassword;

    @FindBy(xpath="//input[@name='agree']")
    WebElement chkPolicy;

    @FindBy(xpath="//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

public void setFirstName(String fname) {
    txtFirstname.sendKeys(fname);
}

public void setLastName(String lname) {
    txtLastname.sendKeys(lname);
}

public void setEmail(String email) {
    txtEmail.sendKeys(email);
}

public void setTelephone(String tel) {
    txtTelephone.sendKeys(tel);
}

public void setPassword(String pwd) {
    txtPassword.sendKeys(pwd);
}

public void setConfirmPassword(String pwd) {
    txtConfirmPassword.sendKeys(pwd);
}

public void setPrivacyPolicy() {
    chkPolicy.click();
}

public void clickContinue() {
    //sol 1
    btnContinue.click();

    //sol 2
    //btnContinue.submit();

    //sol 3
    //Actions act = new Actions(driver);
    //act.moveToElement(btnContinue).click().perform();

    //sol 4
    //JavascriptExecutor js = (JavascriptExecutor)driver;
    //js.executeScript("arguments[0].click();", btnContinue);

    //sol 5
    //btnContinue.sendKeys(Keys.RETURN);

    //sol 6
    //WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));
    //mywait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
}

public String getConfirmationMsg() {
    try {
        return (msgConfirmation.getText());
    } catch (Exception e) {
        return (e.getMessage());
    }
}
}
