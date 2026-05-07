package com.tharindus.ProductManagementSystem.controller;

import com.tharindus.ProductManagementSystem.model.Product;
import com.tharindus.ProductManagementSystem.model.Review;
import com.tharindus.ProductManagementSystem.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;

    @GetMapping("/id")
    public ResponseEntity<Review> getReviewById(@PathVariable Long id){
        return reviewService.getReviewbyId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/id")
    public ResponseEntity<Review> editReview(@PathVariable Long id, @Valid Review review){
        Review editReview = reviewService.updateReview(id, review);
        return new ResponseEntity<>(editReview, HttpStatus.OK);
    }

    @DeleteMapping("/id")
    public ResponseEntity<Void> deleteReview(@PathVariable Long id){
        reviewService.deleteReview(id);
        return ResponseEntity.notFound().build();
    }
}
