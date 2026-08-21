package com.digitallibrary.service;

import com.digitallibrary.dto.*;
import com.digitallibrary.entity.User;
import com.digitallibrary.exception.BusinessException;
import com.digitallibrary.repository.UserRepository;
import com.digitallibrary.security.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class AuthService {
    private final UserRepository users;
    private final PasswordEncoder encoder;
    private final AuthenticationManager auth;
    private final JwtService jwt;

    public AuthService(UserRepository u, PasswordEncoder e, AuthenticationManager a, JwtService j) {
        users = u;
        encoder = e;
        auth = a;
        jwt = j;
    }

    public Map<String, Object> register(RegisterRequest r) {
        if (users.existsByEmailIgnoreCase(r.email()))
            throw new BusinessException("Email is already registered");
        User u = new User();
        u.setName(r.name());
        u.setEmail(r.email().toLowerCase());
        u.setPassword(encoder.encode(r.password()));
        u.setRole(User.Role.USER);
        users.save(u);
        return Map.of("token", jwt.generate(new CustomUserDetails(u)), "user", user(u));
    }

    public Map<String, Object> login(LoginRequest r) {
        auth.authenticate(new UsernamePasswordAuthenticationToken(r.email(), r.password()));
        User u = users.findByEmailIgnoreCase(r.email()).orElseThrow();
        return Map.of("token", jwt.generate(new CustomUserDetails(u)), "user", user(u));
    }

    public Map<String, Object> user(User u) {
        return Map.of("id", u.getId(), "name", u.getName(), "email", u.getEmail(), "role", u.getRole(), "active",
                u.isActive(), "createdAt", u.getCreatedAt());
    }
}
