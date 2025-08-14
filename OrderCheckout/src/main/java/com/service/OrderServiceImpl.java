package com.service;

import com.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class OrderServiceImpl implements OrderService {

    @Autowired
    private CartValidator cartValidator;

    @Autowired
    private InventoryService inventoryService;

    @Override
    public String checkout(String cartId) {
        if (!cartValidator.validateCart(cartId)) {
            return "Cart is invalid";
        }

        // Fake cart items
        List<String> itemIds = Arrays.asList("ITEM001", "ITEM002", "ITEM003");

        for (String itemId : itemIds) {
            if (!inventoryService.isAvailable(itemId)) {
                return "Item out of stock: " + itemId;
            }
        }

        return "Checkout successful for " + cartId;
    }
}
