package com.example.travel.services;

import com.example.travel.dao.CartItemRepository;
import com.example.travel.dao.CartRepository;
import com.example.travel.dao.CustomerRepository;
import com.example.travel.entities.Cart;
import com.example.travel.entities.CartItem;
import com.example.travel.entities.Customer;
import com.example.travel.entities.StatusType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    private CustomerRepository customerRepository;
    private CartRepository cartRepository;
    private CartItemRepository cartItemRepository;

    public CheckoutServiceImpl(
            CustomerRepository customerRepository,
            CartRepository cartRepository,
            CartItemRepository cartItemRepository
    ) {
        this.customerRepository = customerRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Customer customer = purchase.getCustomer();
        customer = customerRepository.save(customer);

        Cart cart = purchase.getCart();
        String orderTrackingNumber = generateOrderTrackingNumber();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        cart.setCustomer(customer);

        // Save cart first to generate ID
        Cart savedCart = cartRepository.save(cart);

        // Handle cart items
        Set<CartItem> cartItems = purchase.getCartItems();
        for (CartItem item : cartItems) {
            item.setCart(savedCart);
            cartItemRepository.save(item);
        }

        savedCart.setStatus(StatusType.ordered);
        cartRepository.save(savedCart);

        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}