package pages;

import org.openqa.selenium.*;
import utils.WaitUtils;

public class HomePage {

    WebDriver driver;
    WaitUtils wait;

    By searchBox = By.name("q");

    public HomePage(WebDriver driver){

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void waitForSearchBox(){

        wait.waitForVisible(searchBox);
    }

    public void searchProduct(String product){

        WebElement search = wait.waitForClickable(searchBox);

        search.clear();
        search.sendKeys(product);
        search.sendKeys(Keys.ENTER);
    }
}