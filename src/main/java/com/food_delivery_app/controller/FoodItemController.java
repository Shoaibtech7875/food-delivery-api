package com.food_delivery_app.controller;


import com.food_delivery_app.entity.FoodItem;
import com.food_delivery_app.response.ApiResponse;
import com.food_delivery_app.service.FoodItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodItemController {

    @Autowired
    private FoodItemService foodItemService;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createFood(@RequestBody FoodItem foodItem) {

        FoodItem savedFood = foodItemService.createFood(foodItem);

        ApiResponse response = new ApiResponse(
                "Food created successfully",
                savedFood,
                HttpStatus.CREATED
        );
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> getAllFood() {

        List<FoodItem> foodList = foodItemService.getAllFood();

        ApiResponse response = new ApiResponse(
                "All foods fetched successfully",
                foodList,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> getFoodById(@PathVariable Long id) {

        FoodItem foodItem = foodItemService.getFoodById(id);

        ApiResponse response = new ApiResponse(
                "Food fetched successfully",
                foodItem,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateFood(
            @RequestBody FoodItem foodItem,
            @PathVariable Long id) {

        FoodItem updatedFood = foodItemService.updateFood(foodItem, id);

        ApiResponse response = new ApiResponse(
                "Food updated successfully",
                updatedFood,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteFood(@PathVariable Long id) {

        foodItemService.deleteFood(id);

        ApiResponse response = new ApiResponse(
                "Food deleted successfully",
                null,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
