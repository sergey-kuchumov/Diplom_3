package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    private final By emailInput = By.cssSelector("input[name='name']");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By loginButton = By.cssSelector("[class*='button_button_type_primary']");
    private final By registerLink = By.linkText("Зарегистрироваться");
    private final By forgotPasswordLink = By.linkText("Восстановить пароль");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем страницу входа")
    public LoginPage open() {
        navigateTo("/login");
        wait.until(ExpectedConditions.presenceOfElementLocated(emailInput));
        return this;
    }

    @Step("Вводим email")
    public LoginPage typeEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
        return this;
    }

    @Step("Вводим пароль")
    public LoginPage typePassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
        return this;
    }

    @Step("Нажимаем «Войти»")
    public MainPage submit() {
        driver.findElement(loginButton).click();
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
        return new MainPage(driver);
    }

    @Step("Логинимся под пользователем")
    public MainPage loginAs(String email, String password) {
        typeEmail(email);
        typePassword(password);
        return submit();
    }

    @Step("Переходим на регистрацию по ссылке из формы входа")
    public RegisterPage clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
        return new RegisterPage(driver);
    }

    @Step("Переходим на восстановление пароля по ссылке из формы входа")
    public ForgotPasswordPage clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
        return new ForgotPasswordPage(driver);
    }

}
