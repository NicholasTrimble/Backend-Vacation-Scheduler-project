package com.example.travel.services;

import com.example.travel.entities.Cart;
import com.example.travel.entities.CartItem;
import java.util.Set;

public class Purchase {
    private Cart cart;
    private Set<CartItem> cartItems;

    // Getters and setters
    public Cart getCart() { return cart; }
    public void setCart(Cart cart) { this.cart = cart; }
    public Set<CartItem> getCartItems() { return cartItems; }
    public void setCartItems(Set<CartItem> cartItems) { this.cartItems = cartItems; }
}