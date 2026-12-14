package com.example.bookstore.dto;

public class AuthorResponseDTO {

    private Long id;
    private String name;
    private String biography;

    public AuthorResponseDTO(Long id, String name, String biography) {
        this.id = id;
        this.name = name;
        this.biography = biography;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBiography() {
        return biography;
    }
}