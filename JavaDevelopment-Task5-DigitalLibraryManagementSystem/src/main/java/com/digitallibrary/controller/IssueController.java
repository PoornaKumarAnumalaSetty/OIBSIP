package com.digitallibrary.controller;

import com.digitallibrary.service.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/issues")
public class IssueController extends ApiSupport {
    private final IssueService issues;

    public IssueController(IssueService i) {
        issues = i;
    }

    @PostMapping("/{bookId}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Map<String, Object> issue(@PathVariable Long bookId, Authentication a) {
        return ok("Book issued successfully", issues.issue(bookId, user(a)));
    }

    @PutMapping("/{id}/return")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public Map<String, Object> returnBook(@PathVariable Long id, Authentication a) {
        return ok("Book returned successfully", issues.returnBook(id, user(a),
                a.getAuthorities().stream().anyMatch(x -> x.getAuthority().equals("ROLE_ADMIN"))));
    }

    @GetMapping("/my")
    public Map<String, Object> mine(Authentication a) {
        return ok("Issues retrieved", issues.mine(user(a)));
    }
}
