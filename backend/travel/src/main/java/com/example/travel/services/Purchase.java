package com.example.travel.services;

import com.example.travel.entities.Cart;
import com.example.travel.entities.CartItem;
import com.example.travel.entities.Customer;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}