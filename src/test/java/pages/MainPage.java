package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class MainPage extends BasePage {

    private static final String TAB_BUNS = "Булки";
    private static final String TAB_SAUCES = "Соусы";
    private static final String TAB_FILLINGS = "Начинки";

    private final By loginButton = By.cssSelector("[class*='button_button_type_primary'][class*='button_button_size_large']");
    private final By tabs = By.cssSelector("[class*='tab_tab__']");

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открываем главную страницу")
    public MainPage open() {
        navigateTo("/");
        wait.until(ExpectedConditions.presenceOfElementLocated(tabs));
        return this;
    }

    @Step("Проверяем, что открылась главная страница конструктора")
    public boolean isLoaded() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(tabs));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Кликаем «Войти в аккаунт»")
    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return new LoginPage(driver);
    }

    private WebElement findTabByName(String name) {
        List<WebElement> tabElements = driver.findElements(tabs);
        for (WebElement tab : tabElements) {
            if (name.equals(tab.getText())) {
                return tab;
            }
        }
        throw new org.openqa.selenium.NoSuchElementException("Не найдена вкладка конструктора: " + name);
    }

    private boolean isTabActive(String name) {
        return findTabByName(name).getAttribute("class").contains("tab_tab_type_current");
    }

    @Step("Кликаем на вкладку «Булки»")
    public MainPage clickBunsTab() {
        findTabByName(TAB_BUNS).click();
        return this;
    }

    @Step("Кликаем на вкладку «Соусы»")
    public MainPage clickSaucesTab() {
        findTabByName(TAB_SAUCES).click();
        return this;
    }

    @Step("Кликаем на вкладку «Начинки»")
    public MainPage clickFillingsTab() {
        findTabByName(TAB_FILLINGS).click();
        return this;
    }

    public boolean isBunsTabActive() {
        return isTabActive(TAB_BUNS);
    }

    public boolean isSaucesTabActive() {
        return isTabActive(TAB_SAUCES);
    }

    public boolean isFillingsTabActive() {
        return isTabActive(TAB_FILLINGS);
    }

}
