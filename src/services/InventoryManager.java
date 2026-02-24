package services;

import models.Product;
import java.util.*;

public class InventoryManager {
    private Map<String, Product> productMap;
    private List<Product> productList;
    private int lowStockThreshold;

    public InventoryManager() {
        this.productMap = new HashMap<>();
        this.productList = new ArrayList<>();
        this.lowStockThreshold = 10;
    }

    public void addProduct(Product product) {
        if (productMap.containsKey(product.getProductId())) {
            System.out.println("Product already exists. Use update instead.");
            return;
        }
        productMap.put(product.getProductId(), product);
        productList.add(product);
        System.out.println("Product added successfully!");
    }

    public void removeProduct(String productId) {
        Product product = productMap.remove(productId);
        if (product != null) {
            productList.remove(product);
            System.out.println("Product removed successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    public void updateStock(String productId, int newStock) {
        Product product = productMap.get(productId);
        if (product != null) {
            product.setStock(newStock);
            System.out.println("Stock updated successfully!");
        } else {
            System.out.println("Product not found!");
        }
    }

    public Product searchById(String productId) {
        return productMap.get(productId);
    }

    public List<Product> searchByName(String name) {
        List<Product> results = new ArrayList<>();
        for (Product product : productList) {
            if (product.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(product);
            }
        }
        return results;
    }

    public Product binarySearchByStock(int targetStock) {
        List<Product> sorted = new ArrayList<>(productList);
        sorted.sort(Comparator.comparingInt(Product::getStock));
        
        int left = 0, right = sorted.size() - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (sorted.get(mid).getStock() == targetStock) {
                return sorted.get(mid);
            } else if (sorted.get(mid).getStock() < targetStock) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public List<Product> getLowStockProducts() {
        List<Product> lowStock = new ArrayList<>();
        for (Product product : productList) {
            if (product.getStock() < lowStockThreshold) {
                lowStock.add(product);
            }
        }
        return lowStock;
    }

    public void displayAllProducts() {
        if (productList.isEmpty()) {
            System.out.println("No products in inventory.");
            return;
        }
        System.out.println("\n" + "=".repeat(100));
        System.out.println("INVENTORY LIST");
        System.out.println("=".repeat(100));
        for (Product product : productList) {
            System.out.println(product);
        }
        System.out.println("=".repeat(100));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }

    public void loadProducts(List<Product> products) {
        for (Product product : products) {
            productMap.put(product.getProductId(), product);
            productList.add(product);
        }
    }
}
