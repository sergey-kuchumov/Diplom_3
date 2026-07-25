package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected static final String BASE_URL = "https://qa-stellarburgers.education-services.ru";

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By logo = By.cssSelector(".AppHeader_header__logo__2D0X2 a");
    private final By constructorLink = By.linkText("Конструктор");
    private final By accountLink = By.linkText("Личный Кабинет");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void navigateTo(String path) {
        driver.get(BASE_URL + path);
    }

    protected void clickReliably(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    @Step("Кликаем по логотипу Stellar Burgers")
    public MainPage clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
        return new MainPage(driver);
    }

    @Step("Кликаем по ссылке «Конструктор»")
    public MainPage clickConstructorLink() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
        return new MainPage(driver);
    }

    @Step("Кликаем по ссылке «Личный кабинет»")
    public void clickAccountLink() {
        wait.until(ExpectedConditions.elementToBeClickable(accountLink)).click();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

}
