package com.bookstore.util;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDTO {

    @Data
    public static class Request {
        @NotNull(message = "Items are required")
        @Size(min = 1, message = "Order must have at least one item")
        private List<ItemRequest> items;

        @NotBlank(message = "Shipping address is required")
        private String shippingAddress;
    }

    @Data
    public static class ItemRequest {
        @NotNull(message = "Book ID is required")
        private Long bookId;

        @Min(value = 1, message = "Quantity must be at least 1")
        private int quantity;
    }

    @Data
    public static class Response {
        private Long id;
        private Long userId;
        private String userEmail;
        private List<ItemResponse> items;
        private BigDecimal totalAmount;
        private String status;
        private String shippingAddress;
        private LocalDateTime createdAt;
    }

    @Data
    public static class ItemResponse {
        private Long bookId;
        private String bookTitle;
        private String bookAuthor;
        private int quantity;
        private BigDecimal unitPrice;
        private BigDecimal subtotal;
    }
}
