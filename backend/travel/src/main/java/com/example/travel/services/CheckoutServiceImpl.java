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

    private final CustomerRepository customerRepository;
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;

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
        String orderTrackingNumber = generateOrderTrackingNumber();

        Customer customer = purchase.getCustomer();
        if (customer.getId() != null) {
            customer = customerRepository.findById(customer.getId()).orElseThrow();
        } else {
            customer = customerRepository.save(customer);
        }

        Cart cart = new Cart();
        cart.setOrderTrackingNumber(orderTrackingNumber);
        cart.setCustomer(customer);
        cart.setStatus(StatusType.ordered);
        cart.setParty_size(purchase.getCart().getParty_size());
        cart.setPackage_price(purchase.getCart().getPackage_price());

        Cart savedCart = cartRepository.save(cart);

        Set<CartItem> cartItems = purchase.getCartItems();
        if (cartItems != null) {
            for (CartItem item : cartItems) {
                item.setCart(savedCart);
                cartItemRepository.save(item);
            }
        }


        return new PurchaseResponse(orderTrackingNumber);
    }

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }
}