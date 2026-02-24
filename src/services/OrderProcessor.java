package services;

import models.Order;
import models.Product;
import java.util.*;

public class OrderProcessor {
    private InventoryManager inventoryManager;
    private List<Order> orders;

    public OrderProcessor(InventoryManager inventoryManager) {
        this.inventoryManager = inventoryManager;
        this.orders = new ArrayList<>();
    }

    public void processOrder(Order order) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("PROCESSING ORDER: " + order.getOrderId());
        System.out.println("=".repeat(80));

        boolean canFulfill = true;
        for (Map.Entry<String, Integer> item : order.getItems().entrySet()) {
            Product product = inventoryManager.searchById(item.getKey());
            if (product == null) {
                System.out.println("ERROR: Product " + item.getKey() + " not found!");
                canFulfill = false;
                break;
            }
            if (product.getStock() < item.getValue()) {
                System.out.println("ERROR: Insufficient stock for " + product.getName() +
                        " (Required: " + item.getValue() + ", Available: " + product.getStock() + ")");
                canFulfill = false;
                break;
            }
        }

        if (canFulfill) {
            for (Map.Entry<String, Integer> item : order.getItems().entrySet()) {
                Product product = inventoryManager.searchById(item.getKey());
                product.setStock(product.getStock() - item.getValue());
                product.incrementSales(item.getValue());
                System.out.println("Fulfilled: " + product.getName() + " x" + item.getValue());
            }
            order.setStatus("COMPLETED");
            System.out.println("\nOrder " + order.getOrderId() + " completed successfully!");
        } else {
            order.setStatus("FAILED");
            System.out.println("\nOrder " + order.getOrderId() + " failed!");
        }

        orders.add(order);
        System.out.println("=".repeat(80));
    }

    public void displayLowStockAlert() {
        List<Product> lowStock = inventoryManager.getLowStockProducts();
        System.out.println("\n" + "=".repeat(80));
        System.out.println("LOW STOCK ALERT (Stock < 10)");
        System.out.println("=".repeat(80));
        if (lowStock.isEmpty()) {
            System.out.println("All products have sufficient stock.");
        } else {
            for (Product product : lowStock) {
                System.out.printf("⚠ %s - Only %d units left!\n", product.getName(), product.getStock());
            }
        }
        System.out.println("=".repeat(80));
    }
}
