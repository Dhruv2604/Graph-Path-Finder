package graphpathfinder;

import java.util.*;

public class DFSTraversal {
    private static List<String> order = new ArrayList<>();
    private static Set<String> visited = new LinkedHashSet<>();

    public static void dfs(Graph graph, String start) {
        if (!graph.hasCity(start)) {
            System.out.println("  [!] City not found.");
            return;
        }
        order.clear();
        visited.clear();

        dfsHelper(graph, start);

        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │           DFS TRAVERSAL RESULT           │");
        System.out.println("  └─────────────────────────────────────────┘");
        System.out.println("  Order: " + String.join(" → ", order) + "\n");
    }

    private static void dfsHelper(Graph graph, String city) {
        visited.add(city);
        order.add(city);
        for (Edge edge : graph.getNeighbors(city)) {
            if (!visited.contains(edge.destination)) {
                dfsHelper(graph, edge.destination);
            }
        }
    }
}
