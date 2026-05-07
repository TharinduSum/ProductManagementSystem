package com.tharindus.ProductManagementSystem.repository;

import com.tharindus.ProductManagementSystem.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
}
