package com.example.bookstore_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.bookstore_api.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> , JpaSpecificationExecutor<Book>{
	// Custom search method
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Optional: search by genre also
    List<Book> findByGenreContainingIgnoreCase(String genre);

    // Optional: search by both title and genre
    List<Book> findByTitleContainingIgnoreCaseOrGenreContainingIgnoreCase(String title, String genre);
}
