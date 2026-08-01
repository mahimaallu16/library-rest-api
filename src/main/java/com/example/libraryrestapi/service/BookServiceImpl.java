package com.example.libraryrestapi.service;

import com.example.libraryrestapi.dto.BookRequestDTO;
import com.example.libraryrestapi.dto.BookResponseDTO;
import com.example.libraryrestapi.exception.DuplicateResourceException;
import com.example.libraryrestapi.exception.ResourceNotFoundException;
import com.example.libraryrestapi.mapper.BookMapper;
import com.example.libraryrestapi.model.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final List<Book> books = new ArrayList<>();
    private Long nextId = 1L;

    @Override
    public BookResponseDTO addBook(BookRequestDTO requestDTO) {

        for (Book existingBook : books) {
            if (existingBook.getIsbn().equals(requestDTO.getIsbn())) {
                throw new DuplicateResourceException("ISBN already exists");
            }
        }

        Book book = BookMapper.toBook(requestDTO);
        book.setId(nextId++);

        books.add(book);

        return BookMapper.toResponseDTO(book);
    }

    @Override
    public List<BookResponseDTO> getAllBooks() {

        List<BookResponseDTO> response = new ArrayList<>();

        for (Book book : books) {
            response.add(BookMapper.toResponseDTO(book));
        }

        return response;
    }

    @Override
    public BookResponseDTO getBookById(Long id) {

        for (Book book : books) {
            if (book.getId().equals(id)) {
                return BookMapper.toResponseDTO(book);
            }
        }

        throw new ResourceNotFoundException("Book not found with id " + id);
    }

    @Override
    public BookResponseDTO updateBook(Long id, BookRequestDTO requestDTO) {

        for (Book book : books) {

            if (book.getId().equals(id)) {

                for (Book existingBook : books) {
                    if (!existingBook.getId().equals(id)
                            && existingBook.getIsbn().equals(requestDTO.getIsbn())) {
                        throw new DuplicateResourceException("ISBN already exists");
                    }
                }

                book.setTitle(requestDTO.getTitle());
                book.setAuthor(requestDTO.getAuthor());
                book.setPrice(requestDTO.getPrice());
                book.setIsbn(requestDTO.getIsbn());

                return BookMapper.toResponseDTO(book);
            }
        }

        throw new ResourceNotFoundException("Book not found with id " + id);
    }

    @Override
    public void deleteBook(Long id) {

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getId().equals(id)) {
                books.remove(i);
                return;
            }
        }

        throw new ResourceNotFoundException("Book not found with id " + id);
    }
}