package com.digitallibrary.service;

import com.digitallibrary.entity.User;
import com.digitallibrary.exception.BusinessException;
import com.digitallibrary.exception.ResourceNotFoundException;
import com.digitallibrary.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class UserService {
    private final UserRepository users;

    public UserService(UserRepository u) {
        users = u;
    }

    public User byId(Long id) {
        return users.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public List<User> all() {
        return users.findAll();
    }

    public User current(String email) {
        return users.findByEmailIgnoreCase(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public User status(Long id, boolean active) {
        User u = byId(id);
        if (!active && u.getRole() == User.Role.ADMIN) {
            throw new BusinessException("Administrator accounts cannot be deactivated");
        }
        u.setActive(active);
        return users.save(u);
    }
}
