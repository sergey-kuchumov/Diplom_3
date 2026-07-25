package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotPasswordPage extends BasePage {

    private final By emailInput = By.cssSelector("input[type='text']");
    private final By loginLink = By.linkText("Войти");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем страницу восстановления пароля")
    public ForgotPasswordPage open() {
        navigateTo("/forgot-password");
        wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        return this;
    }

    @Step("Переходим на вход по ссылке из формы восстановления пароля")
    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

}
