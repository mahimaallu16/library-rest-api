package com.example.libraryrestapi.dto;

public class BookResponseDTO {
    private Long id;
    private String title;
    private String author;
    private double price;
    private String isbn;

    public BookResponseDTO() {
    }

    public BookResponseDTO(String author, Long id, String isbn, double price, String title) {
        this.author = author;
        this.id = id;
        this.isbn = isbn;
        this.price = price;
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
