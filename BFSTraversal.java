package graphpathfinder;

import java.util.*;

public class BFSTraversal {

    public static void bfs(Graph graph, String start) {
        if (!graph.hasCity(start)) {
            System.out.println("  [!] City not found.");
            return;
        }

        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, Integer> level = new HashMap<>();

        queue.add(start);
        visited.add(start);
        level.put(start, 0);

        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │           BFS TRAVERSAL RESULT           │");
        System.out.println("  └─────────────────────────────────────────┘");

        int currentLevel = -1;
        while (!queue.isEmpty()) {
            String city = queue.poll();
            int lvl = level.get(city);
            if (lvl != currentLevel) {
                currentLevel = lvl;
                System.out.print("  Level " + lvl + ": ");
            }
            System.out.print(city + "  ");

            for (Edge edge : graph.getNeighbors(city)) {
                if (!visited.contains(edge.destination)) {
                    visited.add(edge.destination);
                    level.put(edge.destination, lvl + 1);
                    queue.add(edge.destination);
                }
            }
        }
        System.out.println("\n  Order: " + String.join(" → ", visited) + "\n");
    }
}
