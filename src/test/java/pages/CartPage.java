package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class CartPage {

    WebDriver driver;
    WaitUtils wait;

    By placeOrder = By.xpath("//span[text()='Place Order']");

    public CartPage(WebDriver driver){

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void proceedToCheckout(){

        wait.waitForClickable(placeOrder).click();
    }
}