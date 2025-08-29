package com.example.bookstore_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bookstore_api.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
	List<Author> findByNameContainingIgnoreCase(String name);
}

