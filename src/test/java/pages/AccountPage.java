package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AccountPage extends BasePage {

    private final By profileLink = By.linkText("Профиль");
    private final By orderHistoryLink = By.linkText("История заказов");
    private final By logoutButton = By.cssSelector("[class*='Account_button__']");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ждём загрузки личного кабинета")
    public AccountPage waitUntilLoaded() {
        wait.until(ExpectedConditions.presenceOfElementLocated(logoutButton));
        return this;
    }

    @Step("Нажимаем «Выход»")
    public LoginPage clickLogout() {
        driver.findElement(logoutButton).click();
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

}
