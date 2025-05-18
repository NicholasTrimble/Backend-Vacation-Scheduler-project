package com.example.travel.services;

import com.example.travel.entities.Cart;
import com.example.travel.dao.CartRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {
    private final CartRepository cartRepository;

    public CheckoutServiceImpl(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    @Override
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart cart = purchase.getCart();
        cart.setOrderTrackingNumber(UUID.randomUUID().toString());
        cartRepository.save(cart);
        return new PurchaseResponse(cart.getOrderTrackingNumber());
    }
}