package com.tharindus.ProductManagementSystem.service;

import com.tharindus.ProductManagementSystem.model.Review;
import com.tharindus.ProductManagementSystem.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    //get all reviews for products
    public List<Review> getAllReviews(){
        return reviewRepository.findAll();
    }

    //add a review to product
    public Review createReview(Review review){
        return reviewRepository.save(review);
    }

    //get a single review by ID
    public Optional<Review> getReviewbyId(Long id){
        return reviewRepository.findById(id);
    }

    //update review
    public Review updateReview(Long id, Review review){
        Review editReview = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found for:"+ id));
        editReview.setRating(review.getRating());
        editReview.setComment(review.getComment());
        editReview.setReviewerName(review.getReviewerName());

        return reviewRepository.save(editReview);
    }

    //delete a review by ID
    public void deleteReview(Long id){
        reviewRepository.deleteById(id);
    }

}
