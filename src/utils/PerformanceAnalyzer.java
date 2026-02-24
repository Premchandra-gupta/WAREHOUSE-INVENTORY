package utils;

public class PerformanceAnalyzer {
    
    public static void printComplexityAnalysis() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TIME & SPACE COMPLEXITY ANALYSIS");
        System.out.println("=".repeat(80));
        
        System.out.println("\n1. INVENTORY OPERATIONS:");
        System.out.println("   - Add Product: O(1) time, O(1) space [HashMap insertion]");
        System.out.println("   - Remove Product: O(1) time, O(1) space [HashMap deletion]");
        System.out.println("   - Search by ID: O(1) time, O(1) space [HashMap lookup]");
        System.out.println("   - Search by Name: O(n) time, O(1) space [Linear scan]");
        System.out.println("   - Update Stock: O(1) time, O(1) space [Direct access]");
        
        System.out.println("\n2. OPTIMIZATION FEATURES:");
        System.out.println("   - Binary Search: O(log n) time, O(1) space [Sorted array search]");
        System.out.println("   - Segment Tree Build: O(n) time, O(n) space [Tree construction]");
        System.out.println("   - Segment Tree Query: O(log n) time, O(1) space [Range query]");
        System.out.println("   - Segment Tree Update: O(log n) time, O(1) space [Point update]");
        System.out.println("   - Greedy Allocation: O(n log n) time, O(n) space [Sorting + allocation]");
        System.out.println("   - Dijkstra's Algorithm: O((V + E) log V) time, O(V) space [Shortest path]");
        
        System.out.println("\n3. ADVANCED FEATURES:");
        System.out.println("   - Low Stock Alert: O(n) time, O(k) space [k = low stock items]");
        System.out.println("   - Best-Seller Tracking: O(log n) time, O(n) space [PriorityQueue operations]");
        System.out.println("   - Order Processing: O(m) time, O(m) space [m = items in order]");
        
        System.out.println("\n4. FILE OPERATIONS:");
        System.out.println("   - Save Inventory: O(n) time, O(1) space [Write all products]");
        System.out.println("   - Load Inventory: O(n) time, O(n) space [Read all products]");
        
        System.out.println("\n5. OVERALL SPACE COMPLEXITY:");
        System.out.println("   - Total: O(n) where n = number of products");
        System.out.println("   - HashMap: O(n), Segment Tree: O(n), PriorityQueue: O(n)");
        System.out.println("=".repeat(80) + "\n");
    }

    public static long measureExecutionTime(Runnable operation) {
        long start = System.nanoTime();
        operation.run();
        long end = System.nanoTime();
        return (end - start) / 1000;
    }
}
