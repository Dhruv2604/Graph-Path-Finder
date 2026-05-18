package graphpathfinder;

import java.util.*;

public class Graph {
    private Map<String, List<Edge>> adjacencyList;
    private boolean isDirected;

    public Graph(boolean isDirected) {
        this.adjacencyList = new LinkedHashMap<>();
        this.isDirected = isDirected;
    }

    public void addCity(String city) {
        adjacencyList.putIfAbsent(city, new ArrayList<>());
    }

    public boolean addRoad(String src, String dest, int distance) {
        if (!adjacencyList.containsKey(src) || !adjacencyList.containsKey(dest)) {
            System.out.println("  [!] One or both cities not found. Add cities first.");
            return false;
        }
        adjacencyList.get(src).add(new Edge(dest, distance));
        if (!isDirected) {
            adjacencyList.get(dest).add(new Edge(src, distance));
        }
        return true;
    }

    public Map<String, List<Edge>> getAdjacencyList() {
        return adjacencyList;
    }

    public Set<String> getCities() {
        return adjacencyList.keySet();
    }

    public List<Edge> getNeighbors(String city) {
        return adjacencyList.getOrDefault(city, new ArrayList<>());
    }

    public boolean hasCity(String city) {
        return adjacencyList.containsKey(city);
    }

    public void printGraph() {
        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │           CURRENT CITY GRAPH             │");
        System.out.println("  └─────────────────────────────────────────┘");
        if (adjacencyList.isEmpty()) {
            System.out.println("  [empty graph]");
            return;
        }
        for (Map.Entry<String, List<Edge>> entry : adjacencyList.entrySet()) {
            System.out.print("  " + entry.getKey() + " ──► ");
            if (entry.getValue().isEmpty()) {
                System.out.println("[no outgoing roads]");
            } else {
                List<String> neighbors = new ArrayList<>();
                for (Edge e : entry.getValue()) neighbors.add(e.toString());
                System.out.println(String.join(" | ", neighbors));
            }
        }
        System.out.println();
    }
}
