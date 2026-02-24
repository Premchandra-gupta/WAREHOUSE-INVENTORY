package models;

public class Product implements Comparable<Product> {
    private String productId;
    private String name;
    private int stock;
    private double price;
    private int salesCount;
    private String section;

    public Product(String productId, String name, int stock, double price, String section) {
        this.productId = productId;
        this.name = name;
        this.stock = stock;
        this.price = price;
        this.section = section;
        this.salesCount = 0;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public int getStock() { return stock; }
    public double getPrice() { return price; }
    public int getSalesCount() { return salesCount; }
    public String getSection() { return section; }

    public void setStock(int stock) { this.stock = stock; }
    public void setPrice(double price) { this.price = price; }
    public void setSection(String section) { this.section = section; }
    public void incrementSales(int count) { this.salesCount += count; }

    @Override
    public int compareTo(Product other) {
        return Integer.compare(other.salesCount, this.salesCount);
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Stock: %d | Price: $%.2f | Sales: %d | Section: %s",
                productId, name, stock, price, salesCount, section);
    }

    public String toFileString() {
        return productId + "," + name + "," + stock + "," + price + "," + salesCount + "," + section;
    }

    public static Product fromFileString(String line) {
        String[] parts = line.split(",");
        Product p = new Product(parts[0], parts[1], Integer.parseInt(parts[2]), 
                               Double.parseDouble(parts[3]), parts[5]);
        p.salesCount = Integer.parseInt(parts[4]);
        return p;
    }
}
