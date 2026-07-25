package tests;

import api.User;
import api.UserClient;
import org.junit.After;
import org.junit.Test;
import pages.RegisterPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private String accessToken;

    @After
    public void cleanUpUser() {
        if (accessToken != null) {
            userClient.delete(accessToken);
        }
    }

    @Test
    public void userCanRegisterWithValidData() {
        User user = User.random();

        RegisterPage registerPage = new RegisterPage(driver).open();
        registerPage.fillForm(user.getName(), user.getEmail(), user.getPassword());
        registerPage.submit();

        assertTrue(driver.getCurrentUrl().contains("/login"));

        accessToken = userClient.login(user.getEmail(), user.getPassword());
    }

    @Test
    public void registrationWithShortPasswordShowsValidationError() {
        User user = User.random();

        RegisterPage registerPage = new RegisterPage(driver).open();
        registerPage.fillForm(user.getName(), user.getEmail(), "12345");
        registerPage.submitExpectingValidationError();

        assertTrue(registerPage.isPasswordErrorShown());
        assertTrue(driver.getCurrentUrl().contains("/register"));
    }

}
