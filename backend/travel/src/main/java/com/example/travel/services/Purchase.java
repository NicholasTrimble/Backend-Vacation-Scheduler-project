package com.example.travel.services;

import com.example.travel.entities.Cart;
import com.example.travel.entities.CartItem;
import jakarta.validation.constraints.NotNull; // Correct import for Spring Boot 3.x
import java.util.Set;

public class Purchase {
    @NotNull(message = "Cart cannot be null")
    private Cart cart;

    @NotNull(message = "At least one cart item is required")
    private Set<CartItem> cartItems;

    // Getters and setters
    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }
}