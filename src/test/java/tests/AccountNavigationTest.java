package tests;

import api.User;
import api.UserClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pages.AccountPage;
import pages.LoginPage;
import pages.MainPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AccountNavigationTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void loginAsNewUser() {
        user = User.random();
        accessToken = userClient.register(user);

        new MainPage(driver).open();
        new LoginPage(driver).open().loginAs(user.getEmail(), user.getPassword());
    }

    @After
    public void cleanUpUser() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    public void accountLinkOpensPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickAccountLink();

        assertTrue(driver.getCurrentUrl().endsWith("/account"));
    }

    @Test
    public void constructorLinkFromAccountReturnsToMainPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickAccountLink();
        AccountPage accountPage = new AccountPage(driver).waitUntilLoaded();

        accountPage.clickConstructorLink();

        assertEquals("https://qa-stellarburgers.education-services.ru/", driver.getCurrentUrl());
    }

    @Test
    public void logoFromAccountReturnsToMainPage() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickAccountLink();
        AccountPage accountPage = new AccountPage(driver).waitUntilLoaded();

        accountPage.clickLogo();

        assertEquals("https://qa-stellarburgers.education-services.ru/", driver.getCurrentUrl());
    }

    @Test
    public void logoutButtonSignsUserOut() {
        MainPage mainPage = new MainPage(driver);
        mainPage.clickAccountLink();
        AccountPage accountPage = new AccountPage(driver).waitUntilLoaded();

        accountPage.clickLogout();

        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

}
