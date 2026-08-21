package com.digitallibrary.controller;

import com.digitallibrary.service.IssueService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/issues")
@PreAuthorize("hasRole('ADMIN')")
public class AdminIssueController extends ApiSupport {
    private final IssueService issues;

    public AdminIssueController(IssueService issues) {
        this.issues = issues;
    }

    @GetMapping
    public Map<String, Object> all() {
        return ok("All issues retrieved", issues.all());
    }
}
