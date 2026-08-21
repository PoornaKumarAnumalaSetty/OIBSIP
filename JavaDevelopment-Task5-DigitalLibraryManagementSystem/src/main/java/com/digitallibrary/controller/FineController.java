package com.digitallibrary.controller;

import com.digitallibrary.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/fines")
public class FineController extends ApiSupport {
    private final FineService fines;

    public FineController(FineService f) {
        fines = f;
    }

    @GetMapping("/my")
    public Map<String, Object> mine(Authentication a) {
        return ok("Fines retrieved", fines.mine(user(a)));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> all() {
        return ok("Fines retrieved", fines.all());
    }

    @PutMapping("/{id}/pay")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> pay(@PathVariable Long id) {
        return ok("Fine marked as paid", fines.pay(id));
    }
}
