package com.service;

import org.springframework.stereotype.Component;

@Component
public class InventoryServiceImpl implements InventoryService {
    @Override
    public boolean isAvailable(String itemId) {
        return !itemId.equals("ITEM003"); // simulate out-of-stock
    }
}
