package com.example.bookstore_api.controller;

import com.example.bookstore_api.entity.Review;
import com.example.bookstore_api.service.ReviewService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // USER can add review to a book
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{bookId}/user/{userId}")
    public Review addReview(@PathVariable Long bookId,
                            @PathVariable Long userId,
                            @RequestBody Review review) {
        return reviewService.addReview(bookId, userId, review);
    }

    // Anyone (USER or ADMIN) can see reviews of a book
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @GetMapping("/book/{bookId}")
    public List<Review> getReviewsForBook(@PathVariable Long bookId) {
        return reviewService.getReviewsForBook(bookId);
    }

    // Only ADMIN can delete a review
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{reviewId}")
    public void deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
    }
}
