package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.Order;
import com.food_delivery_app.entity.OrderStatus;
import com.food_delivery_app.entity.Review;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.OrderItemRepository;
import com.food_delivery_app.repository.OrderRepository;
import com.food_delivery_app.repository.ReviewRepository;
import com.food_delivery_app.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImple implements ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Override
    public Review createReview(Review review) {
        Order order = orderRepository.findById(review.getOrder().getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found"));

        // Order delivered hona chahiye
        if (order.getStatus() != OrderStatus.DELIVERED) {
            throw new RuntimeException("Review can be added only after delivery.");
        }

        // Food us order me hona chahiye
        boolean foodExists = orderItemRepository.existsByOrderIdAndFoodItemId(
                order.getId(),
                review.getFoodItem().getId()
        );

        if (!foodExists) {
            throw new RuntimeException("This food does not belong to this order.");
        }

        // Same user hona chahiye
        if (!order.getUser().getId().equals(review.getUser().getId())) {
            throw new RuntimeException("You are not allowed to review this order.");
        }

        // Ek hi review allow
        boolean alreadyReviewed = reviewRepository.existsByUserIdAndFoodItemId(
                review.getUser().getId(),
                review.getFoodItem().getId()
        );

        if (alreadyReviewed) {
            throw new RuntimeException("You have already reviewed this food.");
        }

        return reviewRepository.save(review);
    }

    @Override
    public List<Review> getAllReview() {
        return reviewRepository.findAll();
    }

    @Override
    public Review getReviewById(Long id) {

        return reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));
    }

    @Override
    public Review updateReview(Review review, Long id) {

        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));

        existingReview.setRating(review.getRating());
        existingReview.setComment(review.getComment());
        existingReview.setUser(review.getUser());
        existingReview.setFoodItem(review.getFoodItem());
        existingReview.setOrder(review.getOrder());

        return reviewRepository.save(existingReview);
    }

    @Override
    public void deleteReview(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Review not found with id : " + id));

        reviewRepository.delete(review);
    }

    @Override
    public List<Review> getReviewByFoodId(Long foodId) {

        return reviewRepository.findByFoodItemId(foodId);
    }

    @Override
    public Double getAverageRating(Long foodId) {

        List<Review> reviews = reviewRepository.findByFoodItemId(foodId);

        if (reviews.isEmpty()) {
            return 0.0;
        }

        double totalRating = 0;

        for (Review review : reviews) {
            totalRating += review.getRating();
        }

        return totalRating / reviews.size();
    }
}
