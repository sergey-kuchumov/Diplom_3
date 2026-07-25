package tests;

import driver.DriverFactory;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;

public abstract class BaseTest {

    protected WebDriver driver;

    @Before
    public void setUpDriver() {
        driver = DriverFactory.createDriver();
    }

    @After
    public void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

}
