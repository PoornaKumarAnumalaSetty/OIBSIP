package com.digitallibrary.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String author;
    @NotBlank
    @Column(unique = true, nullable = false)
    private String isbn;
    @NotBlank
    private String category;
    @Min(0)
    private int quantity;
    @Min(0)
    private int availableQuantity;
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String v) {
        title = v;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String v) {
        author = v;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String v) {
        isbn = v;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String v) {
        category = v;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int v) {
        quantity = v;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int v) {
        availableQuantity = v;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
