package services;

import models.Product;
import models.WarehouseSection;
import java.util.*;

public class OptimizationService {
    private Map<String, WarehouseSection> sections;

    public OptimizationService() {
        this.sections = new HashMap<>();
        initializeSections();
    }

    private void initializeSections() {
        sections.put("A1", new WarehouseSection("A1", 1000));
        sections.put("A2", new WarehouseSection("A2", 800));
        sections.put("B1", new WarehouseSection("B1", 1200));
        sections.put("B2", new WarehouseSection("B2", 600));
        sections.put("C1", new WarehouseSection("C1", 1500));
    }

    public void optimizeStorageAllocation(List<Product> products) {
        List<Product> sortedProducts = new ArrayList<>(products);
        sortedProducts.sort((p1, p2) -> Integer.compare(p2.getStock(), p1.getStock()));

        List<WarehouseSection> sortedSections = new ArrayList<>(sections.values());
        sortedSections.sort((s1, s2) -> Integer.compare(s2.getAvailableSpace(), s1.getAvailableSpace()));

        System.out.println("\n" + "=".repeat(80));
        System.out.println("GREEDY STORAGE ALLOCATION");
        System.out.println("=".repeat(80));

        for (Product product : sortedProducts) {
            boolean allocated = false;
            for (WarehouseSection section : sortedSections) {
                if (section.getAvailableSpace() >= product.getStock()) {
                    section.addLoad(product.getStock());
                    product.setSection(section.getSectionId());
                    System.out.printf("Allocated %s (Stock: %d) to Section %s\n",
                            product.getName(), product.getStock(), section.getSectionId());
                    allocated = true;
                    break;
                }
            }
            if (!allocated) {
                System.out.printf("WARNING: Cannot allocate %s (Stock: %d) - Insufficient space\n",
                        product.getName(), product.getStock());
            }
        }

        System.out.println("\nSection Status:");
        for (WarehouseSection section : sortedSections) {
            System.out.println(section);
        }
        System.out.println("=".repeat(80));
    }

    public Map<String, WarehouseSection> getSections() {
        return sections;
    }
}
