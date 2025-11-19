package com.ai.inventory.wk11lab;

public class DriverClass {

    public static void main(String[] args) throws InterruptedException {

        InventoryMgmt inventory = new InventoryMgmt();
        String productId = "P1001";

        // Initialize stock
        inventory.addStock(productId, 50);

        // TASK 1: Thread for sales (removing stock)
        Runnable salesTask = () -> {
            while (!Thread.currentThread().isInterrupted()) {
                inventory.removeStock(productId, 5);
                sleep(500);
            }
        };

        // TASK 2: Thread for supplier (adding stock)
        Runnable supplierTask = () -> {
            while (!Thread.currentThread().isInterrupted()) {
                inventory.addStock(productId, 10);
                sleep(700);
            }
        };

        // TASK 3: Thread for audit (checking stock)
        Runnable auditTask = () -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println(Thread.currentThread().getName() +
                        " checked stock: " + inventory.getStock(productId));
                sleep(600);
            }
        };

        // Create threads
        Thread t1 = new Thread(salesTask, "Sales-Thread");
        Thread t2 = new Thread(supplierTask, "Supplier-Thread");
        Thread t3 = new Thread(auditTask, "Audit-Thread");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Let threads run for 3 seconds
        Thread.sleep(3000);

        // Stop threads safely
        t1.interrupt();
        t2.interrupt();
        t3.interrupt();

        // Wait for threads to finish
        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nFinal Inventory for " + productId + ": " +
                inventory.getStock(productId));
        System.out.println("Inventory Management Ended.");
    }

    // Simple sleep helper
    private static void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
