package graphpathfinder;

import java.util.*;

public class Dijkstra {

    public static void findShortestPath(Graph graph, String source, String destination) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        Set<String> visited = new HashSet<>();

        for (String city : graph.getCities()) {
            dist.put(city, Integer.MAX_VALUE);
            parent.put(city, null);
        }

        if (!graph.hasCity(source) || !graph.hasCity(destination)) {
            System.out.println("  [!] City not found in graph.");
            return;
        }

        dist.put(source, 0);
        pq.add(source);

        while (!pq.isEmpty()) {
            String current = pq.poll();
            if (visited.contains(current)) continue;
            visited.add(current);

            if (current.equals(destination)) break;

            for (Edge edge : graph.getNeighbors(current)) {
                if (!visited.contains(edge.destination)) {
                    int newDist = dist.get(current) + edge.weight;
                    if (newDist < dist.get(edge.destination)) {
                        dist.put(edge.destination, newDist);
                        parent.put(edge.destination, current);
                        pq.add(edge.destination);
                    }
                }
            }
        }

        if (dist.get(destination) == Integer.MAX_VALUE) {
            System.out.println("  [!] No path found from " + source + " to " + destination);
            return;
        }

        // Reconstruct path
        List<String> path = new ArrayList<>();
        String curr = destination;
        while (curr != null) {
            path.add(0, curr);
            curr = parent.get(curr);
        }

        System.out.println("\n  ┌─────────────────────────────────────────┐");
        System.out.println("  │         DIJKSTRA SHORTEST PATH           │");
        System.out.println("  └─────────────────────────────────────────┘");
        System.out.println("  Route : " + String.join(" → ", path));
        System.out.println("  Total : " + dist.get(destination) + " km");
        System.out.println("  Stops : " + (path.size() - 1) + " intermediate cities\n");
    }
}
