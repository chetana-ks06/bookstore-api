package com.example.bookstore.dto;

import java.math.BigDecimal;

public class BookResponseDTO {

    private Long id;
    private String title;
    private String description;
    private BigDecimal price;
    private Integer quantity;

    private Long categoryId;
    private String categoryName;

    private Long authorId;
    private String authorName;

    public BookResponseDTO(
            Long id,
            String title,
            String description,
            BigDecimal price,
            Integer quantity,
            Long categoryId,
            String categoryName,
            Long authorId,
            String authorName) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }
}