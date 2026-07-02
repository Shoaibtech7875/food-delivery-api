package com.food_delivery_app.service;

import com.food_delivery_app.entity.Review;

import java.util.List;

public interface ReviewService {

    Review createReview(Review review);

    List<Review> getAllReview();

    Review getReviewById(Long id);

    Review updateReview(Review review,Long id);

    void deleteReview(Long id);

    List<Review> getReviewByFoodId(Long foodId);

    Double getAverageRating(Long foodId);
}
