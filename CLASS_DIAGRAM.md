# CLASS DIAGRAM & ARCHITECTURE

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         PRESENTATION LAYER                       │
│                            Main.java                             │
│                    (CLI Interactive Menu)                        │
└────────────────────────────┬────────────────────────────────────┘
                             │
┌────────────────────────────┴────────────────────────────────────┐
│                         SERVICE LAYER                            │
├──────────────────┬──────────────────┬──────────────────┬────────┤
│ InventoryManager │ OptimizationSvc  │ WarehouseGraph   │OrderPrc│
│  - HashMap       │  - Greedy Algo   │  - Dijkstra      │- PQueue│
│  - ArrayList     │  - Sections      │  - Adjacency List│- Orders│
│  - SegmentTree   │                  │                  │        │
└────────┬─────────┴────────┬─────────┴────────┬─────────┴────┬───┘
         │                  │                  │              │
┌────────┴──────────────────┴──────────────────┴──────────────┴───┐
│                          MODEL LAYER                             │
├──────────────────┬──────────────────────┬────────────────────────┤
│    Product       │  WarehouseSection    │       Order            │
│  - productId     │  - sectionId         │  - orderId             │
│  - name          │  - capacity          │  - items (Map)         │
│  - stock         │  - currentLoad       │  - status              │
│  - price         │  - adjacentSections  │  - timestamp           │
│  - salesCount    │                      │                        │
│  - section       │                      │                        │
└──────────────────┴──────────────────────┴────────────────────────┘
         │                  │                  │
┌────────┴──────────────────┴──────────────────┴──────────────────┐
│                         UTILITY LAYER                            │
├──────────────────┬──────────────────────┬────────────────────────┤
│  SegmentTree     │    FileHandler       │  PerformanceAnalyzer   │
│  - tree[]        │  - saveInventory()   │  - printAnalysis()     │
│  - build()       │  - loadInventory()   │  - measureTime()       │
│  - query()       │                      │                        │
│  - update()      │                      │                        │
└──────────────────┴──────────────────────┴────────────────────────┘
```

## Detailed Class Diagrams

### 1. Product Class
```
┌─────────────────────────────────────┐
│           <<Model>>                 │
│            Product                  │
├─────────────────────────────────────┤
│ - productId: String                 │
│ - name: String                      │
│ - stock: int                        │
│ - price: double                     │
│ - salesCount: int                   │
│ - section: String                   │
├─────────────────────────────────────┤
│ + Product(id, name, stock, price)   │
│ + getProductId(): String            │
│ + getName(): String                 │
│ + getStock(): int                   │
│ + setStock(int): void               │
│ + incrementSales(int): void         │
│ + compareTo(Product): int           │
│ + toString(): String                │
│ + toFileString(): String            │
│ + fromFileString(String): Product   │
└─────────────────────────────────────┘
        │
        │ implements
        ▼
┌─────────────────────┐
│ Comparable<Product> │
└─────────────────────┘
```

### 2. InventoryManager Class
```
┌──────────────────────────────────────────────┐
│           <<Service>>                        │
│        InventoryManager                      │
├──────────────────────────────────────────────┤
│ - productMap: HashMap<String, Product>       │
│ - productList: ArrayList<Product>            │
│ - segmentTree: SegmentTree                   │
│ - lowStockThreshold: int                     │
├──────────────────────────────────────────────┤
│ + addProduct(Product): void                  │
│ + removeProduct(String): void                │
│ + updateStock(String, int): void             │
│ + searchById(String): Product                │
│ + searchByName(String): List<Product>        │
│ + binarySearchByStock(int): Product          │
│ + getRangeStockSum(int, int): int            │
│ + getLowStockProducts(): List<Product>       │
│ + displayAllProducts(): void                 │
│ - rebuildSegmentTree(): void                 │
└──────────────────────────────────────────────┘
```

### 3. OptimizationService Class
```
┌──────────────────────────────────────────────┐
│           <<Service>>                        │
│       OptimizationService                    │
├──────────────────────────────────────────────┤
│ - sections: Map<String, WarehouseSection>    │
├──────────────────────────────────────────────┤
│ + OptimizationService()                      │
│ + optimizeStorageAllocation(List): void      │
│ + getSections(): Map                         │
│ - initializeSections(): void                 │
└──────────────────────────────────────────────┘
```

### 4. WarehouseGraph Class
```
┌──────────────────────────────────────────────┐
│           <<Service>>                        │
│         WarehouseGraph                       │
├──────────────────────────────────────────────┤
│ - sections: Map<String, WarehouseSection>    │
├──────────────────────────────────────────────┤
│ + WarehouseGraph(Map)                        │
│ + findShortestPath(String, String): List     │
│ + displayShortestPath(String, String): void  │
│ - buildGraph(): void                         │
└──────────────────────────────────────────────┘
```

### 5. OrderProcessor Class
```
┌──────────────────────────────────────────────┐
│           <<Service>>                        │
│         OrderProcessor                       │
├──────────────────────────────────────────────┤
│ - inventoryManager: InventoryManager         │
│ - bestSellers: PriorityQueue<Product>        │
│ - orders: List<Order>                        │
├──────────────────────────────────────────────┤
│ + OrderProcessor(InventoryManager)           │
│ + processOrder(Order): void                  │
│ + displayBestSellers(int): void              │
│ + displayLowStockAlert(): void               │
│ - updateBestSellers(Product): void           │
└──────────────────────────────────────────────┘
```

### 6. SegmentTree Class
```
┌──────────────────────────────────────────────┐
│           <<Utility>>                        │
│          SegmentTree                         │
├──────────────────────────────────────────────┤
│ - tree: int[]                                │
│ - n: int                                     │
├──────────────────────────────────────────────┤
│ + SegmentTree(int[])                         │
│ + update(int, int): void                     │
│ + query(int, int): int                       │
│ - build(int[], int, int, int): void          │
│ - update(int, int, int, int, int): void      │
│ - query(int, int, int, int, int): int        │
└──────────────────────────────────────────────┘
```

## Data Structure Usage

### HashMap (Product Lookup)
```
productMap: HashMap<String, Product>
┌─────────┬──────────────┐
│  Key    │    Value     │
├─────────┼──────────────┤
│ "P001"  │ Product{...} │
│ "P002"  │ Product{...} │
│ "P003"  │ Product{...} │
└─────────┴──────────────┘
Time: O(1) for get/put
```

### Segment Tree (Range Queries)
```
Stock Array: [50, 200, 150, 75, 5, 8, 300, 120]
                    
Segment Tree:
                    [908]
                   /      \
              [475]        [433]
             /     \       /    \
         [250]   [225] [13]   [420]
         /  \    /  \   / \    /  \
      [50][200][150][75][5][8][300][120]

Query(0,3) = 475 in O(log n)
```

### Priority Queue (Best Sellers)
```
Max Heap (by salesCount):
           [USB Cable: 50]
          /               \
    [Mouse: 40]      [Keyboard: 20]
       /
 [Laptop: 5]

Poll() returns highest sales in O(log n)
```

### Graph (Warehouse Layout)
```
Adjacency List Representation:

A1 → [(A2, 5), (B1, 10)]
A2 → [(A1, 5), (B2, 7), (C1, 15)]
B1 → [(A1, 10), (B2, 6), (C1, 8)]
B2 → [(A2, 7), (B1, 6), (C1, 9)]
C1 → [(A2, 15), (B1, 8), (B2, 9)]

Dijkstra finds shortest path in O((V+E) log V)
```

## Algorithm Flow Diagrams

### Greedy Storage Allocation
```
1. Sort products by stock (descending)
   [USB:300, Mouse:200, Keyboard:150, ...]
   
2. Sort sections by capacity (descending)
   [C1:1500, B1:1200, A1:1000, ...]
   
3. For each product:
   - Find first section with enough space
   - Allocate product to section
   - Update section load
   
Time: O(n log n) for sorting
```

### Dijkstra's Shortest Path
```
1. Initialize distances to infinity
2. Set start distance to 0
3. Use PriorityQueue for min distance
4. For each node:
   - Update neighbor distances
   - Track previous nodes
5. Reconstruct path from end to start

Time: O((V+E) log V)
```

## OOP Principles Applied

### 1. Encapsulation
- All fields are private
- Public getters/setters for controlled access
- Internal methods are private

### 2. Abstraction
- Service layer abstracts complex operations
- Users interact with high-level methods
- Implementation details hidden

### 3. Composition
- InventoryManager HAS-A SegmentTree
- OrderProcessor HAS-A InventoryManager
- WarehouseGraph HAS-A Map of Sections

### 4. Polymorphism
- Product implements Comparable
- Custom compareTo for sorting by sales

### 5. Single Responsibility
- Each class has one clear purpose
- Models: Data representation
- Services: Business logic
- Utils: Helper functions

## Design Patterns

### 1. Service Layer Pattern
Separates business logic from presentation

### 2. Repository Pattern
InventoryManager acts as data repository

### 3. Strategy Pattern
Different search strategies (ID, name, binary)

### 4. Facade Pattern
Main class provides simple interface to complex subsystems
