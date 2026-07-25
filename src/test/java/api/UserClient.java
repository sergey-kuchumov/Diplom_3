package api;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserClient {

    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";

    @Step("Создаём пользователя через API")
    public String register(User user) {
        Map<String, Object> body = new HashMap<>();
        body.put("email", user.getEmail());
        body.put("password", user.getPassword());
        body.put("name", user.getName());

        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(body)
                .post("/auth/register");

        return response.jsonPath().getString("accessToken");
    }

    @Step("Логинимся под пользователем через API")
    public String login(String email, String password) {
        Map<String, Object> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);

        Response response = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(body)
                .post("/auth/login");

        return response.jsonPath().getString("accessToken");
    }

    @Step("Удаляем пользователя через API")
    public void delete(String accessToken) {
        given()
                .baseUri(BASE_URL)
                .header("Authorization", accessToken)
                .delete("/auth/user");
    }

}
