package com.bookstore.inventory_service.controller;

import com.bookstore.inventory_service.entity.Inventory;
import com.bookstore.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping("/{bookId}")
    public ResponseEntity<Inventory> getInventory(@PathVariable String bookId) {
        Optional<Inventory> inventory = inventoryService.getInventory(bookId);
        return inventory.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/reserve")
    public ResponseEntity<String> reserveBook(@RequestParam String bookId,
                                              @RequestParam int quantity) {
        boolean reserved = inventoryService.reserveBook(bookId, quantity);
        if (reserved) {
            return ResponseEntity.ok("Book reserved successfully");
        } else {
            return ResponseEntity.badRequest().body("Not enough stock");
        }
    }
}