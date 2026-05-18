package graphpathfinder;

import java.util.*;

public class CycleDetector {

    // Union-Find for undirected graphs
    private Map<String, String> parent = new HashMap<>();
    private Map<String, Integer> rank = new HashMap<>();

    private void init(Set<String> cities) {
        for (String city : cities) {
            parent.put(city, city);
            rank.put(city, 0);
        }
    }

    private String find(String x) {
        if (!parent.get(x).equals(x)) {
            parent.put(x, find(parent.get(x)));
        }
        return parent.get(x);
    }

    private boolean union(String x, String y) {
        String px = find(x), py = find(y);
        if (px.equals(py)) return false; // cycle!
        if (rank.get(px) < rank.get(py)) { String tmp = px; px = py; py = tmp; }
        parent.put(py, px);
        if (rank.get(px).equals(rank.get(py))) rank.put(px, rank.get(px) + 1);
        return true;
    }

    public void detectCycle(Graph graph) {
        init(graph.getCities());
        boolean hasCycle = false;
        String cycleEdge = "";

        for (String city : graph.getCities()) {
            for (Edge edge : graph.getNeighbors(city)) {
                // Only process each undirected edge once
                if (city.compareTo(edge.destination) < 0) {
                    if (!union(city, edge.destination)) {
                        hasCycle = true;
                        cycleEdge = city + " ↔ " + edge.destination;
                    }
                }
            }
        }

        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │           CYCLE DETECTION RESULT         │");
        System.out.println("  └─────────────────────────────────────────┘");
        if (hasCycle) {
            System.out.println("  ⚠  CYCLE DETECTED in graph!");
            System.out.println("  Found at edge: " + cycleEdge);
        } else {
            System.out.println("  ✓  No cycle found. Graph is acyclic (a tree/forest).");
        }
        System.out.println();
    }
}
