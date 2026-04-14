package utils;

import models.Product;
import java.io.*;
import java.util.*;

public class FileHandler {
    private static final String FILE_PATH = "data/inventory.txt";

    public static void saveInventory(List<Product> products) {
        new File(FILE_PATH).getParentFile().mkdirs();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Product product : products) {
                writer.write(product.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving inventory: " + e.getMessage());
        }
    }

    public static List<Product> loadInventory() {
        List<Product> products = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return products;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                products.add(Product.fromFileString(line));
            }
        } catch (IOException e) {
            System.err.println("Error loading inventory: " + e.getMessage());
        }
        return products;
    }
}
