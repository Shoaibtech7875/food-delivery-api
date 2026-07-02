package com.food_delivery_app.controller;

import com.food_delivery_app.entity.Review;
import com.food_delivery_app.response.ApiResponse;
import com.food_delivery_app.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // Create Review
    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createReview(@RequestBody Review review) {

        Review saveReview = reviewService.createReview(review);

        ApiResponse response = new ApiResponse(
                "Review Created Successfully",
                saveReview,
                HttpStatus.CREATED
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get All Reviews
    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> getAllReview() {

        List<Review> reviews = reviewService.getAllReview();

        ApiResponse response = new ApiResponse(
                "All Reviews Fetched Successfully",
                reviews,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get Review By I'd
    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> getReviewById(@PathVariable Long id) {

        Review review = reviewService.getReviewById(id);

        ApiResponse response = new ApiResponse(
                "Review Fetched Successfully",
                review,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Update Review
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateReview(@RequestBody Review review,
                                                    @PathVariable Long id) {

        Review updatedReview = reviewService.updateReview(review, id);

        ApiResponse response = new ApiResponse(
                "Review Updated Successfully",
                updatedReview,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Delete Review
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long id) {

        reviewService.deleteReview(id);

        ApiResponse response = new ApiResponse(
                "Review Deleted Successfully",
                null,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get Reviews By Food I'd
    @GetMapping("/food/{foodId}")
    public ResponseEntity<ApiResponse> getReviewByFoodId(@PathVariable Long foodId) {

        List<Review> reviews = reviewService.getReviewByFoodId(foodId);

        ApiResponse response = new ApiResponse(
                "Food Reviews Fetched Successfully",
                reviews,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // Get Average Rating of Food
    @GetMapping("/averageRating/{foodId}")
    public ResponseEntity<ApiResponse> getAverageRating(@PathVariable Long foodId) {

        Double averageRating = reviewService.getAverageRating(foodId);

        ApiResponse response = new ApiResponse(
                "Average Rating Fetched Successfully",
                averageRating,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
