package com.food_delivery_app.controller;

import com.food_delivery_app.entity.Cart;
import com.food_delivery_app.implementation.CartServiceImple;
import com.food_delivery_app.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartServiceImple cartServiceImple;

    @PostMapping("/create/{id}")
    public ResponseEntity<ApiResponse> createCart(@PathVariable Long id){

        Cart cart = cartServiceImple.createCart(id);
        ApiResponse response=new ApiResponse(
                "Cart created successfully"
                ,cart
                ,HttpStatus.CREATED);
        return new ResponseEntity<>(response,HttpStatus.CREATED);

    }
    @PostMapping("/addToCart")
    public ResponseEntity<ApiResponse> addToCart(@RequestParam Long cartId,
                                                 @RequestParam Long foodId,
                                                 @RequestParam Integer quantity){
        Cart cart = cartServiceImple.addToCart(cartId, foodId, quantity);

        ApiResponse response=new ApiResponse(
                "Item add to cart Successfully"
                ,cart,
                HttpStatus.ACCEPTED);
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);
    }
    @GetMapping("/getCart/{id}")
    public ResponseEntity<ApiResponse> getCart(@PathVariable Long id){
        Cart cartById = cartServiceImple.getCartById(id);

        ApiResponse response=new ApiResponse(
                "Cart fetched successfully"
                ,cartById
                ,HttpStatus.ACCEPTED);
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/clear/{cartId}")
    public ResponseEntity<ApiResponse> clearCart(@PathVariable Long cartId) {

        cartServiceImple.clearCart(cartId);

        ApiResponse response = new ApiResponse(
                "Cart cleared successfully",
                null,
                HttpStatus.OK
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
