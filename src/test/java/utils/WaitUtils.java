package utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitUtils {

    WebDriver driver;
    WebDriverWait wait;

    public WaitUtils(WebDriver driver){

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public WebElement waitForVisible(By locator){

        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator){

        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForNumberOfElements(By locator, int number){

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, number));
    }
}