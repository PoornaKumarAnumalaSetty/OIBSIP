package com.digitallibrary.controller;

import com.digitallibrary.dto.*;
import com.digitallibrary.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController extends ApiSupport {
    private final AuthService auth;

    public AuthController(AuthService a) {
        auth = a;
    }

    @PostMapping("/register")
    public Map<String, Object> register(@Valid @RequestBody RegisterRequest r) {
        return ok("Registration successful", auth.register(r));
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest r) {
        return ok("Login successful", auth.login(r));
    }
}
