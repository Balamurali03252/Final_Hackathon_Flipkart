package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;

    By products = By.xpath("//a[contains(@href,'/p/')]");

    // Stable Add to Cart locator
    By addToCart = By.xpath("//button[contains(.,'Add to cart')]");

    public ProductPage(WebDriver driver){

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void selectProduct(int index){

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(products, 2));

        List<WebElement> list = driver.findElements(products);

        String parent = driver.getWindowHandle();

        list.get(index - 1).click();

        // wait for page change
        wait.until(driver -> driver.getWindowHandles().size() >= 1);

        Set<String> windows = driver.getWindowHandles();

        for(String w : windows){

            if(!w.equals(parent)){
                driver.switchTo().window(w);
                break;
            }
        }
    }

    public void clickAddToCart(){

        WebElement cartBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(addToCart));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].scrollIntoView(true);", cartBtn);

        wait.until(ExpectedConditions.elementToBeClickable(cartBtn));

        ((JavascriptExecutor)driver)
                .executeScript("arguments[0].click();", cartBtn);
    }
}