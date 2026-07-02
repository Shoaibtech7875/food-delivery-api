package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.Cart;
import com.food_delivery_app.entity.CartItem;
import com.food_delivery_app.entity.FoodItem;
import com.food_delivery_app.entity.User;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.CartItemRepository;
import com.food_delivery_app.repository.CartRepository;
import com.food_delivery_app.repository.FoodItemRepository;
import com.food_delivery_app.repository.UserRepository;
import com.food_delivery_app.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImple implements CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FoodItemRepository foodItemRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public Cart createCart(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Cart cart = new Cart();
        cart.setUser(user);
        cart.setTotalPrice(0.0);

        return cartRepository.save(cart);
    }

    @Override
    public Cart addToCart(Long cartId, Long foodId, Integer quantity) {

        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        FoodItem foodItem = foodItemRepository.findById(foodId)
                .orElseThrow(() -> new ResourceNotFoundException("Food item not found"));

        CartItem cartItem = new CartItem();
        cartItem.setCart(cart);
        cartItem.setFoodItem(foodItem);
        cartItem.setQuantity(quantity);

        // Total price of this item
        cartItem.setTotalPrice(foodItem.getPrice() * quantity);

        // Save cart item
        cartItemRepository.save(cartItem);

        // Update cart total
        cart.setTotalPrice(cart.getTotalPrice() + cartItem.getTotalPrice());

        return cartRepository.save(cart);
    }

    @Override
    public Cart getCartById(Long id) {

        return cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
    }

    @Override
    public void clearCart(Long id) {

        Cart cart = cartRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found"));

        cartItemRepository.deleteAll(cart.getCartItems());

        cart.getCartItems().clear();

        cart.setTotalPrice(0.0);

        cartRepository.save(cart);
    }
}