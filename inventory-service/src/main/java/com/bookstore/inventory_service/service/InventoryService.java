package com.bookstore.inventory_service.service;

import com.bookstore.inventory_service.entity.Inventory;
import com.bookstore.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public Optional<Inventory> getInventory(String bookId) {
        return inventoryRepository.findByBookId(bookId);
    }

    public boolean reserveBook(String bookId, int quantity) {
        Optional<Inventory> inventoryOpt = inventoryRepository.findByBookId(bookId);
        if (inventoryOpt.isPresent()) {
            Inventory inventory = inventoryOpt.get();
            if (inventory.getAvailableQuantity() >= quantity) {
                inventory.setAvailableQuantity(inventory.getAvailableQuantity() - quantity);
                inventoryRepository.save(inventory);
                return true;
            }
        }
        return false;
    }
}