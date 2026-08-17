package tests;

import java.util.UUID;

public record TestUser(String username, String email, String password) {
    public static TestUser unique() {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String username = "at_" + suffix;
        return new TestUser(username, username + "@x.ru", "Skillbox!12345");
    }
}
