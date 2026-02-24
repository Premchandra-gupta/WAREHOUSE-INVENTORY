# Warehouse Inventory Optimization System

## Overview
A production-grade warehouse management system simulating Amazon-style inventory operations with advanced optimization algorithms.

## Features

### Core Inventory Management
- **Add/Remove/Update Products**: O(1) operations using HashMap
- **Search by ID**: O(1) using HashMap
- **Search by Name**: O(n) linear search with partial matching

### Optimization Algorithms
1. **Binary Search**: O(log n) fast product lookup by stock quantity
2. **Segment Tree**: O(log n) range stock queries for warehouse analytics
3. **Greedy Algorithm**: O(n log n) optimal storage allocation
4. **Dijkstra's Algorithm**: O((V+E) log V) shortest picking path in warehouse graph

### Advanced Features
- **Low Stock Alert System**: Real-time monitoring with configurable thresholds
- **Best-Seller Tracking**: Priority Queue (Max Heap) for top products
- **Order Processing**: Automated stock deduction and validation
- **File Persistence**: Save/load inventory data

## Architecture

### Design Patterns
- **Encapsulation**: All fields private with getters/setters
- **Separation of Concerns**: Models, Services, Utils layers
- **Single Responsibility**: Each class has one clear purpose

### Data Structures
- **HashMap**: O(1) product lookup
- **ArrayList**: Dynamic product list
- **PriorityQueue**: Best-seller heap
- **Segment Tree**: Range query optimization
- **Graph (Adjacency List)**: Warehouse layout

## Project Structure
```
src/
├── models/
│   ├── Product.java              # Product entity with Comparable
│   ├── WarehouseSection.java     # Graph node representation
│   └── Order.java                # Order entity
├── services/
│   ├── InventoryManager.java     # Core CRUD + Binary Search
│   ├── OptimizationService.java  # Greedy allocation
│   ├── WarehouseGraph.java       # Dijkstra's shortest path
│   └── OrderProcessor.java       # Order handling + PriorityQueue
├── utils/
│   ├── SegmentTree.java          # Range query data structure
│   ├── FileHandler.java          # I/O operations
│   └── PerformanceAnalyzer.java  # Complexity tracking
└── Main.java                      # CLI interface
```

## Compilation & Execution

### Compile
```bash
cd src
javac Main.java models/*.java services/*.java utils/*.java
```

### Run
```bash
java Main
```

## Sample Usage

### 1. Add Product
```
Product ID: P009
Product Name: Gaming Chair
Stock Quantity: 45
Price: 299.99
Section: B1
```

### 2. Process Order
```
Order ID: ORD001
Product ID: P001
Quantity: 5
Product ID: P002
Quantity: 10
Product ID: done
```

### 3. Optimize Storage
```
Allocated Laptop (Stock: 50) to Section C1
Allocated Mouse (Stock: 200) to Section C1
...
```

### 4. Shortest Path
```
From: A1 To: C1
Path: A1 -> B1 -> C1
Total Distance: 18 meters
```

## Time Complexity Analysis

| Operation | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| Add Product | O(1) | O(1) |
| Remove Product | O(1) | O(1) |
| Search by ID | O(1) | O(1) |
| Search by Name | O(n) | O(k) |
| Binary Search | O(log n) | O(1) |
| Segment Tree Build | O(n) | O(n) |
| Segment Tree Query | O(log n) | O(1) |
| Segment Tree Update | O(log n) | O(1) |
| Greedy Allocation | O(n log n) | O(n) |
| Dijkstra's Algorithm | O((V+E) log V) | O(V) |
| Best-Seller Tracking | O(log n) | O(n) |
| Order Processing | O(m) | O(m) |

**Overall Space Complexity**: O(n) where n = number of products

## Key Algorithms Explained

### 1. Binary Search (Product Lookup)
Sorts products by stock and performs binary search for exact match.
```java
Time: O(log n)
Space: O(1)
```

### 2. Segment Tree (Range Queries)
Builds tree structure for efficient range sum queries on stock levels.
```java
Build: O(n)
Query: O(log n)
Update: O(log n)
```

### 3. Greedy Storage Allocation
Sorts products by stock (descending) and sections by capacity (descending), then allocates greedily.
```java
Time: O(n log n)
Space: O(n)
```

### 4. Dijkstra's Shortest Path
Uses priority queue to find optimal picking route between warehouse sections.
```java
Time: O((V+E) log V)
Space: O(V)
```

## OOP Principles Demonstrated

1. **Encapsulation**: Private fields with public accessors
2. **Abstraction**: Service layer abstracts complex operations
3. **Polymorphism**: Comparable interface for Product sorting
4. **Composition**: Services compose models and utilities

## Sample Output

```
================================================================================
  WAREHOUSE INVENTORY OPTIMIZATION SYSTEM
  Amazon-Style Warehouse Management
================================================================================

MAIN MENU
--------------------------------------------------------------------------------
1.  Add Product
2.  Remove Product
...
15. Exit
--------------------------------------------------------------------------------

Enter choice: 8

================================================================================
GREEDY STORAGE ALLOCATION
================================================================================
Allocated USB Cable (Stock: 300) to Section C1
Allocated Mouse (Stock: 200) to Section C1
Allocated Keyboard (Stock: 150) to Section C1
Allocated Desk Lamp (Stock: 120) to Section B1
Allocated Monitor (Stock: 75) to Section B1
Allocated Laptop (Stock: 50) to Section B1
Allocated Webcam (Stock: 8) to Section A2
Allocated Headphones (Stock: 5) to Section A2

Section Status:
Section: C1 | Capacity: 1500 | Load: 650 | Available: 850
Section: B1 | Capacity: 1200 | Load: 245 | Available: 955
Section: A1 | Capacity: 1000 | Load: 0 | Available: 1000
Section: A2 | Capacity: 800 | Load: 13 | Available: 787
Section: B2 | Capacity: 600 | Load: 0 | Available: 600
================================================================================
Execution time: 1234 microseconds
```

## Performance Highlights

- **Fast Lookups**: HashMap ensures O(1) product retrieval
- **Efficient Range Queries**: Segment Tree reduces O(n) to O(log n)
- **Optimal Allocation**: Greedy algorithm maximizes space utilization
- **Smart Routing**: Dijkstra finds shortest warehouse paths
- **Real-time Analytics**: Priority Queue tracks best-sellers dynamically

## Future Enhancements

- Multi-threading for concurrent order processing
- Database integration (JDBC)
- REST API layer
- Machine learning for demand forecasting
- Real-time dashboard with JavaFX

## Author
Built with Core Java demonstrating advanced DSA and OOP concepts.
