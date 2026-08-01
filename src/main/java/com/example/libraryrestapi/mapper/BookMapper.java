package com.example.libraryrestapi.mapper;

import com.example.libraryrestapi.dto.BookRequestDTO;
import com.example.libraryrestapi.dto.BookResponseDTO;
import com.example.libraryrestapi.model.Book;

public class BookMapper {

    public static Book toBook(BookRequestDTO dto) {

        Book book = new Book();

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setPrice(dto.getPrice());
        book.setIsbn(dto.getIsbn());

        return book;
    }

    public static BookResponseDTO toResponseDTO(Book book) {

        BookResponseDTO dto = new BookResponseDTO();

        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setAuthor(book.getAuthor());
        dto.setPrice(book.getPrice());
        dto.setIsbn(book.getIsbn());

        return dto;
    }

}