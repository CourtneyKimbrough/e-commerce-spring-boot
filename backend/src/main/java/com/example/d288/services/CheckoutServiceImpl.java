package com.example.d288.services;

import com.example.d288.dao.CustomerRepository;
import com.example.d288.entities.Cart;
import com.example.d288.entities.CartItem;
import com.example.d288.entities.Customer;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import static com.example.d288.entities.StatusType.ordered;

@Service
public class CheckoutServiceImpl implements CheckoutService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EntityManager entityManager; // We'll need this for detaching

    private String generateOrderTrackingNumber() {
        return UUID.randomUUID().toString();
    }

    @Override
    @Transactional
    public PurchaseResponse placeOrder(Purchase purchase) {
        Cart incomingCart = purchase.getCart();
        Set<CartItem> cartItems = purchase.getCartItems();

        // Validate incoming data
        if (incomingCart == null || cartItems == null || cartItems.isEmpty()) {
            return new PurchaseResponse("ERROR: Cannot place order with empty cart.");
        }

        Cart newCart = new Cart();

        newCart.setPackage_price(incomingCart.getPackage_price());
        newCart.setParty_size(incomingCart.getParty_size());
        newCart.setStatus(ordered);


        entityManager.detach(incomingCart);


        cartItems.forEach(item -> newCart.add(item));

        String orderTrackingNumber = generateOrderTrackingNumber();
        newCart.setOrderTrackingNumber(orderTrackingNumber);

        Customer customer = purchase.getCustomer();
        customer.add(newCart); // Add the new cart to the customer

        customerRepository.save(customer);

        return new PurchaseResponse(orderTrackingNumber);
    }
}