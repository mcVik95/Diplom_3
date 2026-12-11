package api;

import java.util.UUID;

public class TestUser {

    private final String email;
    private final String password;
    private final String name;

    public TestUser() {
        this.email = "test_" + UUID.randomUUID() + "@yandex.ru";
        this.password = "TestPassword123";
        this.name = "Test User";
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