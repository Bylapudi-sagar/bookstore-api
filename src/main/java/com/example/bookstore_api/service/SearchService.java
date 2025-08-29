package com.example.bookstore_api.service;

import com.example.bookstore_api.dto.BookDTO;
import com.example.bookstore_api.dto.AuthorDTO;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SearchService {

    private final BookService bookService;
    private final AuthorService authorService;

    public SearchService(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    public Map<String, Object> search(String query) {
        List<BookDTO> books = bookService.searchBooks(query);
        List<AuthorDTO> authors = authorService.searchAuthors(query);

        Map<String, Object> result = new HashMap<>();
        result.put("books", books);
        result.put("authors", authors);
        return result;
    }
}
