package com.example.bookstore_api.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.bookstore_api.dto.BookDTO;
import com.example.bookstore_api.dto.PagedResponse;
import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.exception.NotFoundException;
import com.example.bookstore_api.repository.BookRepository;
import com.example.bookstore_api.specification.BookSpecification;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    // ----------------- CRUD -----------------
    public List<Book> getAll() {
        return bookRepo.findAll();
    }

    public Book getById(Long id) {
        return bookRepo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
    }

  
    public Book create(Book book) {
        return bookRepo.save(book);
    }

    public Book update(Long id, Book updated) {
        Book book = bookRepo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
        book.setTitle(updated.getTitle());
        book.setGenre(updated.getGenre());
        book.setPrice(updated.getPrice());
        book.setAuthor(updated.getAuthor()); // keep if your Book has author as String
        return bookRepo.save(book);
    }

    public void delete(Long id) {
        Book book = bookRepo.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
        bookRepo.delete(book);
    }

    // ----------------- Pagination & Filtering -----------------
    public Page<Book> getBooks(String title, String genre, Double minPrice, Double maxPrice, Pageable pageable) {
        Specification<Book> spec = Specification.where(BookSpecification.hasTitle(title))
                .and(BookSpecification.hasGenre(genre))
                .and(BookSpecification.priceBetween(minPrice, maxPrice));

        return bookRepo.findAll(spec, pageable);
    }

    public PagedResponse<Book> getBooksPaged(String title, String genre, Double minPrice, Double maxPrice, Pageable pageable) {
        Specification<Book> spec = Specification.where(BookSpecification.hasTitle(title))
                .and(BookSpecification.hasGenre(genre))
                .and(BookSpecification.priceBetween(minPrice, maxPrice));

        Page<Book> page = bookRepo.findAll(spec, pageable);

        return new PagedResponse<>(
                page.getContent(),
                new PagedResponse.Pagination(
                        page.getNumber(),
                        page.getSize(),
                        page.getTotalElements(),
                        page.getTotalPages(),
                        page.isLast()
                )
        );
    }

    public List<BookDTO> searchBooks(String query) {
        return bookRepo.findByTitleContainingIgnoreCase(query)
                .stream()
                .map(book -> new BookDTO(
                        book.getId(),
                        book.getTitle(),
                        book.getGenre(),
                        book.getPrice(),
                        book.getAuthor() != null ? book.getAuthor().getName() : null
                ))
                .collect(Collectors.toList());
    }

                       

    
}
