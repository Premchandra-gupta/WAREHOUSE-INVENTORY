package services;

import models.WarehouseSection;
import java.util.*;

public class WarehouseGraph {
    private Map<String, WarehouseSection> sections;

    public WarehouseGraph(Map<String, WarehouseSection> sections) {
        this.sections = new HashMap<>();
        initializeSections();
        buildGraph();
    }

    private void initializeSections() {
        sections.put("A1", new WarehouseSection("A1", 1000));
        sections.put("A2", new WarehouseSection("A2", 800));
        sections.put("B1", new WarehouseSection("B1", 1200));
        sections.put("B2", new WarehouseSection("B2", 600));
        sections.put("C1", new WarehouseSection("C1", 1500));
    }

    private void buildGraph() {
        sections.get("A1").addAdjacentSection("A2", 5);
        sections.get("A1").addAdjacentSection("B1", 10);
        
        sections.get("A2").addAdjacentSection("A1", 5);
        sections.get("A2").addAdjacentSection("B2", 7);
        sections.get("A2").addAdjacentSection("C1", 15);
        
        sections.get("B1").addAdjacentSection("A1", 10);
        sections.get("B1").addAdjacentSection("B2", 6);
        sections.get("B1").addAdjacentSection("C1", 8);
        
        sections.get("B2").addAdjacentSection("A2", 7);
        sections.get("B2").addAdjacentSection("B1", 6);
        sections.get("B2").addAdjacentSection("C1", 9);
        
        sections.get("C1").addAdjacentSection("A2", 15);
        sections.get("C1").addAdjacentSection("B1", 8);
        sections.get("C1").addAdjacentSection("B2", 9);
    }

    public List<String> findShortestPath(String start, String end) {
        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> previous = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));

        for (String section : sections.keySet()) {
            distances.put(section, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        pq.offer(start);

        while (!pq.isEmpty()) {
            String current = pq.poll();
            if (current.equals(end)) break;

            WarehouseSection currentSection = sections.get(current);
            for (Map.Entry<String, Integer> neighbor : currentSection.getAdjacentSections().entrySet()) {
                String neighborId = neighbor.getKey();
                int newDist = distances.get(current) + neighbor.getValue();

                if (newDist < distances.get(neighborId)) {
                    distances.put(neighborId, newDist);
                    previous.put(neighborId, current);
                    pq.remove(neighborId);
                    pq.offer(neighborId);
                }
            }
        }

        List<String> path = new ArrayList<>();
        String current = end;
        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }

        return path.isEmpty() || !path.get(0).equals(start) ? new ArrayList<>() : path;
    }

    public void displayShortestPath(String start, String end) {
        List<String> path = findShortestPath(start, end);
        if (path.isEmpty()) {
            System.out.println("No path found!");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("SHORTEST PICKING PATH (Dijkstra's Algorithm)");
        System.out.println("=".repeat(80));
        System.out.println("From: " + start + " To: " + end);
        System.out.println("Path: " + String.join(" -> ", path));
        
        int totalDistance = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            String current = path.get(i);
            String next = path.get(i + 1);
            int distance = sections.get(current).getAdjacentSections().get(next);
            totalDistance += distance;
        }
        System.out.println("Total Distance: " + totalDistance + " meters");
        System.out.println("=".repeat(80));
    }
}
