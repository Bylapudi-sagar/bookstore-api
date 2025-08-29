package com.example.bookstore_api.service;

import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.repository.BookRepository;
import com.example.bookstore_api.repository.AuthorRepository;
import com.example.bookstore_api.service.BookService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Test
    void testGetBookById() {
        BookRepository bookRepo = mock(BookRepository.class);
        AuthorRepository authorRepo = mock(AuthorRepository.class);

        BookService service = new BookService(bookRepo);

        Book book = new Book();
        book.setId(1L);
        book.setTitle("Test Book");

        when(bookRepo.findById(1L)).thenReturn(Optional.of(book));

        Book result = service.getById(1L);
        assertEquals("Test Book", result.getTitle());
    }
}

