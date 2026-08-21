package com.digitallibrary.controller;

import com.digitallibrary.dto.ContactRequest;
import com.digitallibrary.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController extends ApiSupport {
    private final ContactService contact;

    public ContactController(ContactService c) {
        contact = c;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody ContactRequest r) {
        return ok("Message submitted", contact.create(r));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> all() {
        return ok("Messages retrieved", contact.all());
    }

    @PutMapping("/{id}/read")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> read(@PathVariable Long id) {
        return ok("Message marked as read", contact.read(id));
    }
}
