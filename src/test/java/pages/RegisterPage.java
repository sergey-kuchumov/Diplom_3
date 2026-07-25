package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class RegisterPage extends BasePage {

    private final By textInputs = By.cssSelector("input[type='text']");
    private final By passwordInput = By.cssSelector("input[type='password']");
    private final By registerButton = By.cssSelector("[class*='button_button_type_primary']");
    private final By loginLink = By.linkText("Войти");
    private final By passwordError = By.cssSelector(".input__error");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем страницу регистрации")
    public RegisterPage open() {
        navigateTo("/register");
        wait.until(ExpectedConditions.presenceOfElementLocated(passwordInput));
        return this;
    }

    @Step("Заполняем форму регистрации")
    public RegisterPage fillForm(String name, String email, String password) {
        List<WebElement> inputs = driver.findElements(textInputs);
        inputs.get(0).sendKeys(name);
        inputs.get(1).sendKeys(email);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(passwordInput).sendKeys(Keys.TAB);
        return this;
    }

    @Step("Нажимаем «Зарегистрироваться»")
    public LoginPage submit() {
        clickReliably(driver.findElement(registerButton));
        wait.until(ExpectedConditions.urlContains("/login"));
        return new LoginPage(driver);
    }

    @Step("Нажимаем «Зарегистрироваться», ожидая ошибку валидации пароля")
    public RegisterPage submitExpectingValidationError() {
        clickReliably(driver.findElement(registerButton));
        wait.until(ExpectedConditions.presenceOfElementLocated(passwordError));
        return this;
    }

    public boolean isPasswordErrorShown() {
        return !driver.findElements(passwordError).isEmpty();
    }

    @Step("Переходим на вход по ссылке из формы регистрации")
    public LoginPage clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
        return new LoginPage(driver);
    }

}
