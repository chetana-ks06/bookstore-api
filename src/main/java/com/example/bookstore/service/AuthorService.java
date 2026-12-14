package com.example.bookstore.service;

import com.example.bookstore.dto.AuthorRequestDTO;
import com.example.bookstore.dto.AuthorResponseDTO;
import com.example.bookstore.entity.Author;
import com.example.bookstore.repository.AuthorRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public AuthorResponseDTO createAuthor(AuthorRequestDTO request) {
        Author author = new Author(
                request.getName(),
                request.getBiography()
        );

        return convertToDTO(authorRepository.save(author));
    }

    public List<AuthorResponseDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    public AuthorResponseDTO getAuthorById(Long id) {
        Author author = findAuthor(id);
        return convertToDTO(author);
    }

    public AuthorResponseDTO updateAuthor(
            Long id, AuthorRequestDTO request) {

        Author author = findAuthor(id);

        author.setName(request.getName());
        author.setBiography(request.getBiography());

        return convertToDTO(authorRepository.save(author));
    }

    public void deleteAuthor(Long id) {
        Author author = findAuthor(id);
        authorRepository.delete(author);
    }

    private Author findAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Author not found"));
    }

    private AuthorResponseDTO convertToDTO(Author author) {
        return new AuthorResponseDTO(
                author.getId(),
                author.getName(),
                author.getBiography()
        );
    }
}