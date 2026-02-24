package models;

import java.util.*;

public class Order {
    private String orderId;
    private Map<String, Integer> items;
    private String status;
    private long timestamp;

    public Order(String orderId) {
        this.orderId = orderId;
        this.items = new HashMap<>();
        this.status = "PENDING";
        this.timestamp = System.currentTimeMillis();
    }

    public void addItem(String productId, int quantity) {
        items.put(productId, items.getOrDefault(productId, 0) + quantity);
    }

    public String getOrderId() { return orderId; }
    public Map<String, Integer> getItems() { return items; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Order: %s | Items: %d | Status: %s", orderId, items.size(), status);
    }
}
