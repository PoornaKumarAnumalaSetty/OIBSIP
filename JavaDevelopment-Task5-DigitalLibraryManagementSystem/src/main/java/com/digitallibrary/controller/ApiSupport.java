package com.digitallibrary.controller;

import com.digitallibrary.entity.User;
import com.digitallibrary.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import java.util.*;

abstract class ApiSupport {
    protected User user(Authentication a) {
        return ((CustomUserDetails) a.getPrincipal()).getUser();
    }

    protected Map<String, Object> ok(String message, Object data) {
        return Map.of("success", true, "message", message, "data", data);
    }

    protected Map<String, Object> ok(String message) {
        return Map.of("success", true, "message", message);
    }
}
