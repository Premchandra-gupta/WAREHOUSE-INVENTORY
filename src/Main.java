import models.*;
import services.*;
import utils.*;
import java.util.*;

public class Main {
    private static InventoryManager inventoryManager;
    private static WarehouseGraph warehouseGraph;
    private static OrderProcessor orderProcessor;
    private static Scanner scanner;

    public static void main(String[] args) {
        initialize();
        loadSampleData();
        displayWelcome();
        runMenu();
    }

    private static void initialize() {
        inventoryManager = new InventoryManager();
        orderProcessor = new OrderProcessor(inventoryManager);
        scanner = new Scanner(System.in);

        List<Product> savedProducts = FileHandler.loadInventory();
        if (!savedProducts.isEmpty()) {
            inventoryManager.loadProducts(savedProducts);
            System.out.println("Loaded " + savedProducts.size() + " products from file.");
        }
    }

    private static void loadSampleData() {
        if (inventoryManager.getAllProducts().isEmpty()) {
            inventoryManager.addProduct(new Product("P001", "Laptop", 50, 999.99, "A1"));
            inventoryManager.addProduct(new Product("P002", "Mouse", 200, 29.99, "A2"));
            inventoryManager.addProduct(new Product("P003", "Keyboard", 150, 79.99, "B1"));
            inventoryManager.addProduct(new Product("P004", "Monitor", 75, 299.99, "B2"));
            inventoryManager.addProduct(new Product("P005", "Headphones", 5, 149.99, "C1"));
            inventoryManager.addProduct(new Product("P006", "Webcam", 8, 89.99, "A1"));
            inventoryManager.addProduct(new Product("P007", "USB Cable", 300, 9.99, "A2"));
            inventoryManager.addProduct(new Product("P008", "Desk Lamp", 120, 39.99, "B1"));
        }
    }

    private static void displayWelcome() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("  WAREHOUSE INVENTORY OPTIMIZATION SYSTEM");
        System.out.println("  Amazon-Style Warehouse Management");
        System.out.println("=".repeat(80));
    }

    private static void runMenu() {
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter choice: ");

            switch (choice) {
                case 1: addProduct(); break;
                case 2: removeProduct(); break;
                case 3: updateStock(); break;
                case 4: searchProduct(); break;
                case 5: displayAllProducts(); break;
                case 6: performBinarySearch(); break;
                case 7: findShortestPath(); break;
                case 8: processOrder(); break;
                case 9: displayLowStockAlert(); break;
                case 10: saveInventory(); break;
                case 11: performanceAnalysis(); break;
                case 12: exitSystem(); return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n" + "-".repeat(80));
        System.out.println("MAIN MENU");
        System.out.println("-".repeat(80));
        System.out.println("1.  Add Product");
        System.out.println("2.  Remove Product");
        System.out.println("3.  Update Stock");
        System.out.println("4.  Search Product");
        System.out.println("5.  Display All Products");
        System.out.println("6.  Binary Search by Stock");
        System.out.println("7.  Find Shortest Picking Path (Graph)");
        System.out.println("8.  Process Order");
        System.out.println("9.  Low Stock Alert");
        System.out.println("10. Save Inventory to File");
        System.out.println("11. Performance Analysis");
        System.out.println("12. Exit");
        System.out.println("-".repeat(80));
    }

    private static void addProduct() {
        System.out.println("\n--- Add Product ---");
        String id = getStringInput("Product ID: ");
        String name = getStringInput("Product Name: ");
        int stock = getIntInput("Stock Quantity: ");
        double price = getDoubleInput("Price: ");
        String section = getStringInput("Section (A1/A2/B1/B2/C1): ");

        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            inventoryManager.addProduct(new Product(id, name, stock, price, section));
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void removeProduct() {
        System.out.println("\n--- Remove Product ---");
        String id = getStringInput("Product ID: ");
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            inventoryManager.removeProduct(id);
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void updateStock() {
        System.out.println("\n--- Update Stock ---");
        String id = getStringInput("Product ID: ");
        int newStock = getIntInput("New Stock Quantity: ");
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            inventoryManager.updateStock(id, newStock);
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void searchProduct() {
        System.out.println("\n--- Search Product ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        int choice = getIntInput("Choice: ");

        if (choice == 1) {
            String id = getStringInput("Product ID: ");
            long time = PerformanceAnalyzer.measureExecutionTime(() -> {
                Product product = inventoryManager.searchById(id);
                if (product != null) {
                    System.out.println("\nFound: " + product);
                } else {
                    System.out.println("Product not found!");
                }
            });
            System.out.println("Execution time: " + time + " microseconds");
        } else {
            String name = getStringInput("Product Name: ");
            long time = PerformanceAnalyzer.measureExecutionTime(() -> {
                List<Product> results = inventoryManager.searchByName(name);
                if (results.isEmpty()) {
                    System.out.println("No products found!");
                } else {
                    System.out.println("\nSearch Results:");
                    results.forEach(System.out::println);
                }
            });
            System.out.println("Execution time: " + time + " microseconds");
        }
    }

    private static void displayAllProducts() {
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            inventoryManager.displayAllProducts();
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void performBinarySearch() {
        System.out.println("\n--- Binary Search by Stock ---");
        int targetStock = getIntInput("Target Stock Quantity: ");
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            Product product = inventoryManager.binarySearchByStock(targetStock);
            if (product != null) {
                System.out.println("Found: " + product);
            } else {
                System.out.println("No product with exact stock quantity " + targetStock);
            }
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void findShortestPath() {
        if (warehouseGraph == null) {
            warehouseGraph = new WarehouseGraph(null);
        }
        System.out.println("\n--- Shortest Picking Path ---");
        String start = getStringInput("Start Section (A1/A2/B1/B2/C1): ");
        String end = getStringInput("End Section (A1/A2/B1/B2/C1): ");
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            warehouseGraph.displayShortestPath(start, end);
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void processOrder() {
        System.out.println("\n--- Process Order ---");
        String orderId = getStringInput("Order ID: ");
        Order order = new Order(orderId);

        while (true) {
            String productId = getStringInput("Product ID (or 'done' to finish): ");
            if (productId.equalsIgnoreCase("done")) break;
            int quantity = getIntInput("Quantity: ");
            order.addItem(productId, quantity);
        }

        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            orderProcessor.processOrder(order);
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void displayLowStockAlert() {
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            orderProcessor.displayLowStockAlert();
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void saveInventory() {
        long time = PerformanceAnalyzer.measureExecutionTime(() -> {
            FileHandler.saveInventory(inventoryManager.getAllProducts());
            System.out.println("Inventory saved successfully!");
        });
        System.out.println("Execution time: " + time + " microseconds");
    }

    private static void performanceAnalysis() {
        PerformanceAnalyzer.printComplexityAnalysis();
    }

    private static void exitSystem() {
        System.out.println("\nSaving inventory...");
        FileHandler.saveInventory(inventoryManager.getAllProducts());
        System.out.println("Thank you for using Warehouse Inventory System!");
        scanner.close();
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
