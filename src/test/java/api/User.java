package api;

import java.util.Random;

public class User {

    private final String email;
    private final String password;
    private final String name;

    public User(String email, String password, String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public static User random() {
        String email = "stellar-ui-" + System.currentTimeMillis() + new Random().nextInt(10000) + "@yandex.ru";
        return new User(email, "password123", "Test User");
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

}
