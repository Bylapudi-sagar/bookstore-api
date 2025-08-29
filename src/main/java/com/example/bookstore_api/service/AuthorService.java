package com.example.bookstore_api.service;

import org.springframework.stereotype.Service;

import com.example.bookstore_api.dto.AuthorDTO;
import com.example.bookstore_api.entity.Author;
import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.exception.NotFoundException;
import com.example.bookstore_api.exception.ResourceNotFoundException;
import com.example.bookstore_api.repository.AuthorRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService {
    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo) {
        this.repo = repo;
    }

    // ----------------- CRUD -----------------
    public List<Author> getAll() {
        return repo.findAll();
    }

    public Author getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
    }

    public Author create(Author author) {
        return repo.save(author);
    }

    public Author update(Long id, Author updated) {
        Author author = repo.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
        author.setName(updated.getName());
        author.setBio(updated.getBio());
        return repo.save(author);
    }

    public void delete(Long id) {
        Author author = repo.findById(id).orElseThrow(() -> new NotFoundException("Author not found"));
        repo.delete(author);
    }

    // ----------------- Books of Author -----------------
    public List<Book> getBooksByAuthor(Long authorId) {
        Author author = repo.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found"));
        return author.getBooks();
    }

    // ----------------- Search (returns DTOs) -----------------
    public List<AuthorDTO> searchAuthors(String query) {
        return repo.findByNameContainingIgnoreCase(query)
                .stream()
                .map(author -> new AuthorDTO(
                        author.getId(),
                        author.getName(),
                        author.getBio()
                ))
                .collect(Collectors.toList());
    }
}
