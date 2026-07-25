package tests;

import api.User;
import api.UserClient;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MainPage;
import pages.RegisterPage;

import static org.junit.Assert.assertFalse;

public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private User user;
    private String accessToken;

    @Before
    public void createUser() {
        user = User.random();
        accessToken = userClient.register(user);
    }

    @After
    public void cleanUpUser() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    public void loginViaButtonOnMainPage() {
        MainPage mainPage = new MainPage(driver).open();
        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage.loginAs(user.getEmail(), user.getPassword());

        assertFalse(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void loginViaAccountLink() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickAccountLink();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(user.getEmail(), user.getPassword());

        assertFalse(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void loginViaLinkFromRegisterForm() {
        LoginPage loginPage = new RegisterPage(driver).open().clickLoginLink();
        loginPage.loginAs(user.getEmail(), user.getPassword());

        assertFalse(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void loginViaLinkFromForgotPasswordForm() {
        LoginPage loginPage = new ForgotPasswordPage(driver).open().clickLoginLink();
        loginPage.loginAs(user.getEmail(), user.getPassword());

        assertFalse(driver.getCurrentUrl().contains("/login"));
    }

}
