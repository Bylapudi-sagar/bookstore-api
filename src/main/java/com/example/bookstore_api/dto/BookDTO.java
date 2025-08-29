package com.example.bookstore_api.dto;

import com.example.bookstore_api.entity.Author;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {
    private Long id;
    private String title;
    private String genre;
    private Double price;
    private String authorName; // instead of full Author object
}
