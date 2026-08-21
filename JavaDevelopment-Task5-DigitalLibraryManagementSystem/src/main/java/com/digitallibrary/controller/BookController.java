package com.digitallibrary.controller;

import com.digitallibrary.dto.BookRequest;
import com.digitallibrary.service.BookService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController extends ApiSupport {
    private final BookService books;

    public BookController(BookService b) {
        books = b;
    }

    @GetMapping
    public Map<String, Object> all() {
        return ok("Books retrieved", books.all());
    }

    @GetMapping("/{id}")
    public Map<String, Object> one(@PathVariable Long id) {
        return ok("Book retrieved", books.one(id));
    }

    @GetMapping("/search")
    public Map<String, Object> search(@RequestParam String query) {
        return ok("Search results", books.search(query));
    }

    @GetMapping("/category/{category}")
    public Map<String, Object> category(@PathVariable String category) {
        return ok("Category results", books.category(category));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> create(@Valid @RequestBody BookRequest r) {
        return ok("Book created", books.create(r));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody BookRequest r) {
        return ok("Book updated", books.update(id, r));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> delete(@PathVariable Long id) {
        books.delete(id);
        return ok("Book deleted");
    }
}
