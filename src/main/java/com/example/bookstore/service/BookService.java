package com.example.bookstore.service;

import com.example.bookstore.dto.BookRequestDTO;
import com.example.bookstore.dto.BookResponseDTO;
import com.example.bookstore.entity.Book;
import com.example.bookstore.entity.Author;
import com.example.bookstore.entity.Category;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.CategoryRepository;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorRepository authorRepository;

    public BookService(
            BookRepository bookRepository,
            CategoryRepository categoryRepository,
            AuthorRepository authorRepository) {

        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.authorRepository = authorRepository;
    }

    public BookResponseDTO createBook(BookRequestDTO request) {

        Category category = findCategory(request.getCategoryId());
        Author author = findAuthor(request.getAuthorId());

        Book book = new Book(
                request.getTitle(),
                request.getDescription(),
                request.getPrice(),
                request.getQuantity(),
                category,
                author
        );

        return convertToDTO(bookRepository.save(book));
    }

    public List<BookResponseDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Pagination and sorting
    public Page<BookResponseDTO> getAllBooks(Pageable pageable) {
        return bookRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    public BookResponseDTO getBookById(Long id) {
        Book book = findBook(id);
        return convertToDTO(book);
    }

    public BookResponseDTO updateBook(
            Long id, BookRequestDTO request) {

        Book book = findBook(id);

        Category category = findCategory(request.getCategoryId());
        Author author = findAuthor(request.getAuthorId());

        book.setTitle(request.getTitle());
        book.setDescription(request.getDescription());
        book.setPrice(request.getPrice());
        book.setQuantity(request.getQuantity());
        book.setCategory(category);
        book.setAuthor(author);

        return convertToDTO(bookRepository.save(book));
    }

    public void deleteBook(Long id) {
        Book book = findBook(id);
        bookRepository.delete(book);
    }

    public List<BookResponseDTO> searchByTitle(String title) {
        return bookRepository
                .findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<BookResponseDTO> searchByAuthor(String author) {
        return bookRepository
                .findByAuthor_NameContainingIgnoreCase(author)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<BookResponseDTO> filterByCategory(Long categoryId) {
        findCategory(categoryId);

        return bookRepository.findByCategory_Id(categoryId)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<BookResponseDTO> filterByPrice(
            BigDecimal minPrice, BigDecimal maxPrice) {

        if (minPrice.compareTo(maxPrice) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum price cannot be greater than maximum price"
            );
        }

        return bookRepository.findByPriceBetween(minPrice, maxPrice)
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public List<BookResponseDTO> searchBooks(
            String title,
            String author,
            Long categoryId,
            BigDecimal minPrice,
            BigDecimal maxPrice) {

        if (minPrice != null && maxPrice != null
                && minPrice.compareTo(maxPrice) > 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Minimum price cannot be greater than maximum price"
            );
        }

        if (categoryId != null) {
            findCategory(categoryId);
        }

        return bookRepository.searchBooks(
                        title, author, categoryId, minPrice, maxPrice
                ).stream()
                .map(this::convertToDTO)
                .toList();
    }

    private Book findBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));
    }

    private Category findCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found"));
    }

    private Author findAuthor(Long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Author not found"));
    }

    private BookResponseDTO convertToDTO(Book book) {
        return new BookResponseDTO(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getPrice(),
                book.getQuantity(),
                book.getCategory().getId(),
                book.getCategory().getName(),
                book.getAuthor().getId(),
                book.getAuthor().getName()
        );
    }
}