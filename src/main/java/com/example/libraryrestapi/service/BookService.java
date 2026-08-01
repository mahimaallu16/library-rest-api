package com.example.libraryrestapi.service;

import com.example.libraryrestapi.dto.BookRequestDTO;
import com.example.libraryrestapi.dto.BookResponseDTO;

import java.util.List;

public interface BookService {

    BookResponseDTO addBook(BookRequestDTO requestDTO);

    List<BookResponseDTO> getAllBooks();

    BookResponseDTO getBookById(Long id);

    BookResponseDTO updateBook(Long id, BookRequestDTO requestDTO);

    void deleteBook(Long id);
}