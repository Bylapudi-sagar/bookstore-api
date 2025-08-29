package com.example.bookstore_api.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.bookstore_api.entity.Author;
import com.example.bookstore_api.service.AuthorService;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Author> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Author one(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Author create(@Valid @RequestBody Author author) {
        return service.create(author);
    }

    @PutMapping("/{id}")
    public Author update(@PathVariable Long id,@Valid @RequestBody Author author) {
        return service.update(id, author);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
