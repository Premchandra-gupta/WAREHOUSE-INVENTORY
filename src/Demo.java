import models.*;
import services.*;
import utils.*;
import java.util.*;

public class Demo {
    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("  WAREHOUSE INVENTORY OPTIMIZATION SYSTEM - DEMO");
        System.out.println("=".repeat(80));

        // Initialize
        InventoryManager inventoryManager = new InventoryManager();
        OptimizationService optimizationService = new OptimizationService();
        OrderProcessor orderProcessor = new OrderProcessor(inventoryManager);

        // 1. Add Products
        System.out.println("\n[1] ADDING PRODUCTS...");
        inventoryManager.addProduct(new Product("P001", "Laptop", 50, 999.99, "A1"));
        inventoryManager.addProduct(new Product("P002", "Mouse", 200, 29.99, "A2"));
        inventoryManager.addProduct(new Product("P003", "Keyboard", 150, 79.99, "B1"));
        inventoryManager.addProduct(new Product("P004", "Monitor", 75, 299.99, "B2"));
        inventoryManager.addProduct(new Product("P005", "Headphones", 5, 149.99, "C1"));
        inventoryManager.addProduct(new Product("P006", "Webcam", 8, 89.99, "A1"));
        inventoryManager.addProduct(new Product("P007", "USB Cable", 300, 9.99, "A2"));
        inventoryManager.addProduct(new Product("P008", "Desk Lamp", 120, 39.99, "B1"));

        // 2. Display All Products
        System.out.println("\n[2] DISPLAYING ALL PRODUCTS...");
        inventoryManager.displayAllProducts();

        // 3. Search by ID
        System.out.println("\n[3] SEARCHING BY ID (P001)...");
        Product found = inventoryManager.searchById("P001");
        System.out.println("Found: " + found);

        // 4. Search by Name
        System.out.println("\n[4] SEARCHING BY NAME (Mouse)...");
        List<Product> results = inventoryManager.searchByName("Mouse");
        results.forEach(System.out::println);

        // 5. Binary Search
        System.out.println("\n[5] BINARY SEARCH BY STOCK (150)...");
        Product bsResult = inventoryManager.binarySearchByStock(150);
        System.out.println("Found: " + bsResult);

        // 6. Range Query
        System.out.println("\n[6] RANGE STOCK QUERY [0-3]...");
        int rangeSum = inventoryManager.getRangeStockSum(0, 3);
        System.out.println("Total stock in range [0-3]: " + rangeSum);

        // 7. Greedy Storage Optimization
        System.out.println("\n[7] OPTIMIZING STORAGE ALLOCATION...");
        optimizationService.optimizeStorageAllocation(inventoryManager.getAllProducts());

        // 8. Shortest Path
        System.out.println("\n[8] FINDING SHORTEST PATH...");
        WarehouseGraph graph = new WarehouseGraph(optimizationService.getSections());
        graph.displayShortestPath("A1", "C1");

        // 9. Process Orders
        System.out.println("\n[9] PROCESSING ORDERS...");
        Order order1 = new Order("ORD001");
        order1.addItem("P001", 5);
        order1.addItem("P002", 10);
        orderProcessor.processOrder(order1);

        Order order2 = new Order("ORD002");
        order2.addItem("P003", 20);
        order2.addItem("P007", 50);
        orderProcessor.processOrder(order2);

        Order order3 = new Order("ORD003");
        order3.addItem("P002", 30);
        orderProcessor.processOrder(order3);

        // 10. Best Sellers
        System.out.println("\n[10] DISPLAYING BEST SELLERS...");
        orderProcessor.displayBestSellers(5);

        // 11. Low Stock Alert
        System.out.println("\n[11] LOW STOCK ALERT...");
        orderProcessor.displayLowStockAlert();

        // 12. Update Stock
        System.out.println("\n[12] UPDATING STOCK...");
        inventoryManager.updateStock("P005", 50);
        System.out.println("Updated: " + inventoryManager.searchById("P005"));

        // 13. Performance Analysis
        System.out.println("\n[13] PERFORMANCE ANALYSIS...");
        PerformanceAnalyzer.printComplexityAnalysis();

        // 14. Save to File
        System.out.println("\n[14] SAVING INVENTORY TO FILE...");
        FileHandler.saveInventory(inventoryManager.getAllProducts());
        System.out.println("Inventory saved successfully!");

        System.out.println("\n" + "=".repeat(80));
        System.out.println("  DEMO COMPLETED SUCCESSFULLY!");
        System.out.println("=".repeat(80));
    }
}
