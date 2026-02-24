package models;

import java.util.*;

public class WarehouseSection {
    private String sectionId;
    private int capacity;
    private int currentLoad;
    private Map<String, Integer> adjacentSections;

    public WarehouseSection(String sectionId, int capacity) {
        this.sectionId = sectionId;
        this.capacity = capacity;
        this.currentLoad = 0;
        this.adjacentSections = new HashMap<>();
    }

    public String getSectionId() { return sectionId; }
    public int getCapacity() { return capacity; }
    public int getCurrentLoad() { return currentLoad; }
    public int getAvailableSpace() { return capacity - currentLoad; }

    public void addLoad(int load) { this.currentLoad += load; }
    public void removeLoad(int load) { this.currentLoad -= load; }

    public void addAdjacentSection(String sectionId, int distance) {
        adjacentSections.put(sectionId, distance);
    }

    public Map<String, Integer> getAdjacentSections() {
        return adjacentSections;
    }

    @Override
    public String toString() {
        return String.format("Section: %s | Capacity: %d | Load: %d | Available: %d",
                sectionId, capacity, currentLoad, getAvailableSpace());
    }
}
