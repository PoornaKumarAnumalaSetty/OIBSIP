package com.onlineexam.service;

import java.util.HashMap;
import java.util.Map;
import com.onlineexam.model.User;

public class AuthenticationService {
    private final Map<String, User> users = new HashMap<String, User>();

    public AuthenticationService() {
        users.put("student", new User("student", "student123", "Poorna Kumar"));
    }

    public User authenticate(String username, String password) {
        User user = users.get(username);
        return user != null && user.getPassword().equals(password) ? user : null;
    }

    public void updateProfile(User user, String displayName, String newPassword) {
        user.setDisplayName(displayName);
        if (newPassword != null && !newPassword.isEmpty()) {
            user.setPassword(newPassword);
        }
    }
}