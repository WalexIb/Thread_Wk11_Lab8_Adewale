package com.ai.inventory.wk11lab;

import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {

    private Map<String, Integer> inventory = new HashMap<>();

    // Add stock safely
    public synchronized void addStock(String productId, int quantity) {
        int currentStock = inventory.getOrDefault(productId, 0);
        inventory.put(productId, currentStock + quantity);
        System.out.println(Thread.currentThread().getName() +
                " added " + quantity + " units. New stock: " + inventory.get(productId));
    }

    // Remove stock safely (prevent negative inventory)
    public synchronized boolean removeStock(String productId, int quantity) {
        int currentStock = inventory.getOrDefault(productId, 0);

        if (currentStock < quantity) {
            System.out.println(Thread.currentThread().getName() +
                    " failed to remove " + quantity + " units. Not enough stock!");
            return false;
        }

        inventory.put(productId, currentStock - quantity);
        System.out.println(Thread.currentThread().getName() +
                " removed " + quantity + " units. Remaining: " + inventory.get(productId));
        return true;
    }

    public synchronized int getStock(String productId) {
        return inventory.getOrDefault(productId, 0);
    }
}
