package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(){

        driver = DriverFactory.initDriver();

        driver.get("https://www.flipkart.com/");
    }

    @AfterMethod
    public void teardown(){

        if(driver != null)
            driver.quit();
    }
}