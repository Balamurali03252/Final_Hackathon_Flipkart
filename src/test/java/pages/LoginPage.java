package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;
    WaitUtils wait;

    By loginBtn = By.xpath("//a[contains(text(),'Login')]");

    // phone input inside popup
    By phoneInput = By.xpath("//input[@type='text' and @maxlength='10']");

    By requestOtpBtn = By.xpath("//button[contains(text(),'Request OTP')]");

    public LoginPage(WebDriver driver){
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void openLoginPopup(){

        WebElement login = wait.waitForClickable(loginBtn);

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", login);
    }

    public void enterPhoneNumber(String phone){

        WebElement phoneBox = wait.waitForVisible(phoneInput);

        phoneBox.clear();
        phoneBox.sendKeys(phone);
    }

    public void requestOTP(){

        wait.waitForClickable(requestOtpBtn).click();
    }
}