package com.digitallibrary.dto;

import jakarta.validation.constraints.*;

public record BookRequest(@NotBlank String title, @NotBlank String author, @NotBlank String isbn,
        @NotBlank String category, @Min(0) int quantity) {
}
