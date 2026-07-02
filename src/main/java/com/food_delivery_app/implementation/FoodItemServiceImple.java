package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.FoodItem;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.FoodItemRepository;
import com.food_delivery_app.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodItemServiceImple implements FoodItemService {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Override
    public FoodItem createFood(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    @Override
    public List<FoodItem> getAllFood() {
        return foodItemRepository.findAll();
    }

    @Override
    public FoodItem getFoodById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found with id : " + id));
    }

    @Override
    public FoodItem updateFood(FoodItem foodItem, Long id) {

        FoodItem existingFood = foodItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found with id : " + id));

        existingFood.setName(foodItem.getName());
        existingFood.setDescription(foodItem.getDescription());
        existingFood.setPrice(foodItem.getPrice());
        existingFood.setCategory(foodItem.getCategory());
        existingFood.setImageUrl(foodItem.getImageUrl());
        existingFood.setAvailable(foodItem.getAvailable());

        return foodItemRepository.save(existingFood);
    }

    @Override
    public void deleteFood(Long id) {

        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Food not found with id : " + id));

        foodItemRepository.delete(foodItem);
    }
}