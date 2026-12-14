package com.example.bookstore.repository;

import com.example.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByAuthor_NameContainingIgnoreCase(String author);

    List<Book> findByCategory_Id(Long categoryId);

    List<Book> findByPriceBetween(
            BigDecimal minPrice, BigDecimal maxPrice);

    @Query("""
        SELECT b FROM Book b
        WHERE (:title IS NULL OR LOWER(b.title)
            LIKE LOWER(CONCAT('%', :title, '%')))
        AND (:author IS NULL OR LOWER(b.author.name)
            LIKE LOWER(CONCAT('%', :author, '%')))
        AND (:categoryId IS NULL OR b.category.id = :categoryId)
        AND (:minPrice IS NULL OR b.price >= :minPrice)
        AND (:maxPrice IS NULL OR b.price <= :maxPrice)
    """)
    List<Book> searchBooks(
            @Param("title") String title,
            @Param("author") String author,
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice
    );
}