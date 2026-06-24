package com.bookstore.util;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

public class BookDTO {

    @Data
    public static class Request {
        @NotBlank(message = "Title is required")
        private String title;

        @NotBlank(message = "Author is required")
        private String author;

        @NotBlank(message = "ISBN is required")
        private String isbn;

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        private BigDecimal price;

        @Min(value = 0, message = "Stock cannot be negative")
        private int stockQuantity;

        private String description;
        private String genre;
        private String publisher;
        private LocalDate publishedDate;
        private String coverImageUrl;
    }

    @Data
    public static class Response {
        private Long id;
        private String title;
        private String author;
        private String isbn;
        private BigDecimal price;
        private int stockQuantity;
        private String description;
        private String genre;
        private String publisher;
        private LocalDate publishedDate;
        private String coverImageUrl;
        private boolean inStock;
    }
}
