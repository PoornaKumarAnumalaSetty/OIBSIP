package com.digitallibrary.controller;

import com.digitallibrary.service.ReservationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController extends ApiSupport {
    private final ReservationService reservations;

    public ReservationController(ReservationService r) {
        reservations = r;
    }

    @PostMapping("/{bookId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Map<String, Object> create(@PathVariable Long bookId, Authentication a) {
        return ok("Reservation created", reservations.create(bookId, user(a)));
    }

    @GetMapping("/my")
    public Map<String, Object> mine(Authentication a) {
        return ok("Reservations retrieved", reservations.mine(user(a)));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> all() {
        return ok("Reservations retrieved", reservations.all());
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> cancel(@PathVariable Long id, Authentication a) {
        boolean admin = a.getAuthorities().stream().anyMatch(x -> x.getAuthority().equals("ROLE_ADMIN"));
        reservations.cancel(id, user(a), admin);
        return ok("Reservation cancelled");
    }
}
