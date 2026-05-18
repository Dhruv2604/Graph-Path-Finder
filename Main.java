package graphpathfinder;

import java.util.Scanner;

public class Main {
    private static Graph graph = new Graph(false);
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadDefaultGraph();
        printBanner();

        while (true) {
            printMenu();
            System.out.print("  Enter choice: ");
            String input = sc.nextLine().trim();

            switch (input) {
                case "1": addCity(); break;
                case "2": addRoad(); break;
                case "3": shortestPath(); break;
                case "4": bfsTraversal(); break;
                case "5": dfsTraversal(); break;
                case "6": detectCycle(); break;
                case "7": graph.printGraph(); break;
                case "0":
                    System.out.println("\n  Goodbye! Safe travels. 🗺\n");
                    return;
                default:
                    System.out.println("  [!] Invalid option. Try again.\n");
            }
        }
    }

    private static void loadDefaultGraph() {
        String[] cities = {"Mumbai", "Pune", "Nashik", "Nagpur", "Aurangabad",
                           "Surat", "Delhi", "Jaipur", "Ahmedabad", "Indore"};
        for (String c : cities) graph.addCity(c);

        graph.addRoad("Mumbai", "Pune", 150);
        graph.addRoad("Mumbai", "Nashik", 167);
        graph.addRoad("Mumbai", "Surat", 280);
        graph.addRoad("Pune", "Aurangabad", 235);
        graph.addRoad("Pune", "Nagpur", 700);
        graph.addRoad("Nashik", "Aurangabad", 100);
        graph.addRoad("Aurangabad", "Nagpur", 490);
        graph.addRoad("Surat", "Ahmedabad", 265);
        graph.addRoad("Ahmedabad", "Jaipur", 660);
        graph.addRoad("Ahmedabad", "Indore", 400);
        graph.addRoad("Jaipur", "Delhi", 280);
        graph.addRoad("Indore", "Nagpur", 455);
        graph.addRoad("Nagpur", "Delhi", 1090);
    }

    private static void printBanner() {
        System.out.println();
        System.out.println("  ╔═══════════════════════════════════════════╗");
        System.out.println("  ║         GRAPH PATH FINDER v1.0            ║");
        System.out.println("  ║     Dijkstra · BFS · DFS · Cycle Det.     ║");
        System.out.println("  ╚═══════════════════════════════════════════╝");
        System.out.println("  [*] Loaded default Indian city graph (10 cities)\n");
    }

    private static void printMenu() {
        System.out.println("  ─────────────────────────────────────────────");
        System.out.println("  1. Add City");
        System.out.println("  2. Add Road (with distance)");
        System.out.println("  3. Find Shortest Path (Dijkstra)");
        System.out.println("  4. BFS Traversal");
        System.out.println("  5. DFS Traversal");
        System.out.println("  6. Detect Cycle (Union-Find)");
        System.out.println("  7. Print Graph");
        System.out.println("  0. Exit");
        System.out.println("  ─────────────────────────────────────────────");
    }

    private static void addCity() {
        System.out.print("  City name: ");
        String city = sc.nextLine().trim();
        graph.addCity(city);
        System.out.println("  ✓ City '" + city + "' added.\n");
    }

    private static void addRoad() {
        System.out.print("  From city: ");
        String src = sc.nextLine().trim();
        System.out.print("  To city  : ");
        String dest = sc.nextLine().trim();
        System.out.print("  Distance (km): ");
        try {
            int dist = Integer.parseInt(sc.nextLine().trim());
            if (graph.addRoad(src, dest, dist))
                System.out.println("  ✓ Road added: " + src + " ↔ " + dest + " (" + dist + " km)\n");
        } catch (NumberFormatException e) {
            System.out.println("  [!] Invalid distance.\n");
        }
    }

    private static void shortestPath() {
        System.out.print("  Source city     : ");
        String src = sc.nextLine().trim();
        System.out.print("  Destination city: ");
        String dest = sc.nextLine().trim();
        Dijkstra.findShortestPath(graph, src, dest);
    }

    private static void bfsTraversal() {
        System.out.print("  Start city: ");
        String start = sc.nextLine().trim();
        BFSTraversal.bfs(graph, start);
    }

    private static void dfsTraversal() {
        System.out.print("  Start city: ");
        String start = sc.nextLine().trim();
        DFSTraversal.dfs(graph, start);
    }

    private static void detectCycle() {
        new CycleDetector().detectCycle(graph);
    }
}
