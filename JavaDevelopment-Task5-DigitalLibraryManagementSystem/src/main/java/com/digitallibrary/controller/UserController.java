package com.digitallibrary.controller;

import com.digitallibrary.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController extends ApiSupport {
    private final UserService users;
    private final IssueService issues;
    private final ReservationService reservations;
    private final FineService fines;

    public UserController(UserService u, IssueService i, ReservationService r, FineService f) {
        users = u;
        issues = i;
        reservations = r;
        fines = f;
    }

    @GetMapping("/me")
    public Map<String, Object> me(Authentication a) {
        return ok("Profile retrieved", users.current(user(a).getEmail()));
    }

    @GetMapping("/my-issues")
    public Map<String, Object> myIssues(Authentication a) {
        return ok("Issues retrieved", issues.mine(user(a)));
    }

    @GetMapping("/my-reservations")
    public Map<String, Object> myReservations(Authentication a) {
        return ok("Reservations retrieved", reservations.mine(user(a)));
    }

    @GetMapping("/my-fines")
    public Map<String, Object> myFines(Authentication a) {
        return ok("Fines retrieved", fines.mine(user(a)));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> all() {
        return ok("Users retrieved", users.all());
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> status(@PathVariable Long id, @RequestParam boolean active) {
        return ok("User status updated", users.status(id, active));
    }
}
