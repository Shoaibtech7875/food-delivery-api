package com.food_delivery_app.service;

import com.food_delivery_app.entity.FoodItem;

import java.util.List;

public interface FoodItemService {

    FoodItem createFood(FoodItem foodItem);

    List<FoodItem> getAllFood();

    FoodItem getFoodById(Long id);

    FoodItem updateFood(FoodItem foodItem, Long id);

    void deleteFood(Long id);
}
