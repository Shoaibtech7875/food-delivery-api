package com.food_delivery_app.repository;

import com.food_delivery_app.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {

    List<Review> findByFoodItemId(Long foodId);

    boolean existsByUserIdAndFoodItemId(Long id, Long id1);
}
