package com.example.bookstore_api.service;

import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.entity.Review;
import com.example.bookstore_api.entity.User;
import com.example.bookstore_api.exception.NotFoundException;
import com.example.bookstore_api.repository.BookRepository;
import com.example.bookstore_api.repository.ReviewRepository;
import com.example.bookstore_api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;

    public ReviewService(ReviewRepository reviewRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.reviewRepo = reviewRepo;
        this.bookRepo = bookRepo;
        this.userRepo = userRepo;
    }

    public Review addReview(Long bookId, Long userId, Review review) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new NotFoundException("Book not found"));
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        review.setBook(book);
        review.setUser(user);
        return reviewRepo.save(review);
    }

    public List<Review> getReviewsForBook(Long bookId) {
        return reviewRepo.findByBookId(bookId);
    }

    public void deleteReview(Long reviewId) {
        Review review = reviewRepo.findById(reviewId)
                .orElseThrow(() -> new NotFoundException("Review not found"));
        reviewRepo.delete(review);
    }
}
