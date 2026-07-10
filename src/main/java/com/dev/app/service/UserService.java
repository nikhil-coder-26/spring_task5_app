package com.dev.app.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserService {
    private final Map<String, String> users = Map.of(
            "user", "password",
            "admin", "admin123"
    );

    public boolean validateUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
