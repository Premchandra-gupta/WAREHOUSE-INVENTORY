# QUICK START GUIDE

## Prerequisites
- Java JDK 8 or higher
- Command line terminal (CMD/PowerShell/Terminal)

## Installation & Setup

### Step 1: Navigate to Project Directory
```bash
cd pep-project
```

### Step 2: Compile the Project
```bash
cd src
javac Main.java models/*.java services/*.java utils/*.java
```

### Step 3: Run the Application

#### Option A: Interactive Menu
```bash
java Main
```

#### Option B: Demo Mode (Automated)
```bash
javac Demo.java
java Demo
```

## Quick Feature Tour

### 1. Add Your First Product
```
Menu → 1 (Add Product)
ID: P100
Name: Wireless Mouse
Stock: 150
Price: 49.99
Section: A1
```

### 2. Search Products
```
Menu → 4 (Search Product)
Option 1: By ID → Enter P100
Option 2: By Name → Enter "Mouse"
```

### 3. Run Optimization
```
Menu → 8 (Optimize Storage)
→ Automatically allocates products using Greedy Algorithm
```

### 4. Find Shortest Path
```
Menu → 9 (Shortest Path)
Start: A1
End: C1
→ Uses Dijkstra's Algorithm
```

### 5. Process an Order
```
Menu → 10 (Process Order)
Order ID: ORD001
Product ID: P100
Quantity: 10
Product ID: done
```

### 6. View Best Sellers
```
Menu → 11 (Best Sellers)
Top N: 5
→ Shows top-selling products using Priority Queue
```

### 7. Check Low Stock
```
Menu → 12 (Low Stock Alert)
→ Shows products with stock < 10
```

## File Structure After First Run

```
pep-project/
├── data/
│   └── inventory.txt          ← Auto-generated after save
├── src/
│   ├── models/
│   │   ├── Product.java
│   │   ├── Product.class
│   │   ├── WarehouseSection.java
│   │   ├── WarehouseSection.class
│   │   ├── Order.java
│   │   └── Order.class
│   ├── services/
│   │   ├── InventoryManager.java
│   │   ├── InventoryManager.class
│   │   ├── OptimizationService.java
│   │   ├── OptimizationService.class
│   │   ├── WarehouseGraph.java
│   │   ├── WarehouseGraph.class
│   │   ├── OrderProcessor.java
│   │   └── OrderProcessor.class
│   ├── utils/
│   │   ├── SegmentTree.java
│   │   ├── SegmentTree.class
│   │   ├── FileHandler.java
│   │   ├── FileHandler.class
│   │   ├── PerformanceAnalyzer.java
│   │   └── PerformanceAnalyzer.class
│   ├── Main.java
│   ├── Main.class
│   ├── Demo.java
│   └── Demo.class
├── README.md
├── CLASS_DIAGRAM.md
├── SAMPLE_IO.md
└── QUICKSTART.md
```

## Common Commands

### Clean Compiled Files
```bash
# Windows
del /S *.class

# Unix/Linux/Mac
find . -name "*.class" -type f -delete
```

### Recompile Everything
```bash
cd src
javac Main.java models/*.java services/*.java utils/*.java
```

### Run with Saved Data
```bash
java Main
# System automatically loads from data/inventory.txt if exists
```

## Troubleshooting

### Issue: "javac not recognized"
**Solution:** Add Java to PATH or use full path
```bash
"C:\Program Files\Java\jdk-XX\bin\javac" Main.java
```

### Issue: "Cannot find symbol" errors
**Solution:** Compile all files together
```bash
javac Main.java models/*.java services/*.java utils/*.java
```

### Issue: "data/inventory.txt not found"
**Solution:** Directory created automatically on first save (Menu → 13)

### Issue: Class files in wrong location
**Solution:** Always compile from src/ directory
```bash
cd src
javac Main.java models/*.java services/*.java utils/*.java
```

## Feature Checklist

- [x] Add/Remove/Update Products (O(1))
- [x] Search by ID (O(1)) and Name (O(n))
- [x] Binary Search by Stock (O(log n))
- [x] Segment Tree Range Queries (O(log n))
- [x] Greedy Storage Allocation (O(n log n))
- [x] Dijkstra Shortest Path (O((V+E) log V))
- [x] Priority Queue Best Sellers (O(log n))
- [x] Low Stock Alert System
- [x] Order Processing
- [x] File Persistence
- [x] Performance Analysis
- [x] CLI Interactive Menu

## Performance Tips

1. **Large Inventory:** System handles 100K+ products efficiently
2. **Frequent Searches:** Use ID search (O(1)) when possible
3. **Range Queries:** Segment Tree optimizes from O(n) to O(log n)
4. **Path Finding:** Pre-run optimization (Menu 8) before path queries
5. **File Operations:** Save periodically to prevent data loss

## Sample Workflow

```
1. Start Application → java Main
2. View Products → Menu 5
3. Add New Product → Menu 1
4. Optimize Storage → Menu 8
5. Process Orders → Menu 10
6. Check Best Sellers → Menu 11
7. Check Low Stock → Menu 12
8. Save Data → Menu 13
9. Exit → Menu 15
```

## Advanced Usage

### Custom Warehouse Layout
Edit `OptimizationService.java` → `initializeSections()`
```java
sections.put("D1", new WarehouseSection("D1", 2000));
```

### Adjust Low Stock Threshold
Edit `InventoryManager.java` → Constructor
```java
this.lowStockThreshold = 20; // Default is 10
```

### Add Graph Connections
Edit `WarehouseGraph.java` → `buildGraph()`
```java
sections.get("D1").addAdjacentSection("A1", 12);
```

## Testing Scenarios

### Scenario 1: High Volume Orders
```
1. Add 1000 products
2. Process 100 orders
3. Check performance (Menu 14)
4. Verify O(1) and O(log n) operations
```

### Scenario 2: Storage Optimization
```
1. Add products with varying stock levels
2. Run greedy allocation (Menu 8)
3. Verify optimal space utilization
4. Check section loads
```

### Scenario 3: Path Optimization
```
1. Run storage optimization (Menu 8)
2. Find paths between all section pairs
3. Verify shortest distances
4. Compare with manual calculation
```

## Next Steps

1. **Explore Code:** Read through class implementations
2. **Modify Features:** Add custom functionality
3. **Test Edge Cases:** Try boundary conditions
4. **Analyze Performance:** Use Menu 14 for complexity analysis
5. **Extend System:** Add new algorithms or data structures

## Support & Documentation

- **README.md:** Complete project overview
- **CLASS_DIAGRAM.md:** Architecture and design patterns
- **SAMPLE_IO.md:** Detailed input/output examples
- **Code Comments:** Inline documentation in source files

## Key Takeaways

✓ **Core Java Only:** No external dependencies
✓ **Production Ready:** Error handling and validation
✓ **Optimized:** Advanced algorithms and data structures
✓ **Scalable:** Handles large inventories efficiently
✓ **Educational:** Demonstrates DSA and OOP concepts
✓ **Real-World:** Simulates Amazon-style warehouse

---

**Ready to start? Run:** `java Main`

**Need help? Check:** README.md and SAMPLE_IO.md

**Want to learn? Review:** CLASS_DIAGRAM.md for architecture details
