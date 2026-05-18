# 🗺️ Graph Path Finder — Java DSA Project

A console-based Java application that models a **city road network as a weighted undirected graph** and implements core DSA algorithms from scratch.

---

## 🚀 Algorithms Implemented

| Algorithm | Use Case | Time Complexity |
|-----------|----------|----------------|
| Dijkstra's | Shortest path between two cities | O((V + E) log V) |
| BFS | Level-wise traversal | O(V + E) |
| DFS | Deep traversal / path exploration | O(V + E) |
| Union-Find | Cycle detection in undirected graph | O(α(V)) ≈ O(1) |

---

## 🏙️ Preloaded Graph (Indian Cities)

10 cities preloaded on startup:

```
Mumbai ──► Pune(150km) | Nashik(167km) | Surat(280km)
Pune   ──► Aurangabad(235km) | Nagpur(700km)
Nashik ──► Aurangabad(100km)
...and more
```

---

## 🛠️ How to Run

### Prerequisites
- Java 8 or higher
- No external libraries needed

### Steps

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/graph-path-finder.git
cd graph-path-finder

# Compile
javac -d out src/main/java/graphpathfinder/*.java

# Run
java -cp out graphpathfinder.Main
```

---

## 💻 Sample Output

```
╔═══════════════════════════════════════════╗
║         GRAPH PATH FINDER v1.0            ║
║     Dijkstra · BFS · DFS · Cycle Det.     ║
╚═══════════════════════════════════════════╝
[*] Loaded default Indian city graph (10 cities)

Enter choice: 3
Source city     : Mumbai
Destination city: Delhi

┌─────────────────────────────────────────┐
│         DIJKSTRA SHORTEST PATH           │
└─────────────────────────────────────────┘
Route : Mumbai → Surat → Ahmedabad → Jaipur → Delhi
Total : 1485 km
Stops : 4 intermediate cities
```

---

## 📁 Project Structure

```
GraphPathFinder/
├── src/main/java/graphpathfinder/
│   ├── Main.java            ← Entry point & menu
│   ├── Graph.java           ← Adjacency list graph
│   ├── Edge.java            ← Edge model (dest, weight)
│   ├── Dijkstra.java        ← Shortest path algorithm
│   ├── BFSTraversal.java    ← Breadth-first search
│   ├── DFSTraversal.java    ← Depth-first search
│   └── CycleDetector.java   ← Union-Find cycle detection
└── README.md
```

---

## 🧠 Key Concepts Demonstrated

- **Graph Representation**: Adjacency list using `HashMap<String, List<Edge>>`
- **Dijkstra's**: Min-heap via `PriorityQueue` + parent map for path reconstruction
- **Union-Find**: Path compression + union by rank for near O(1) operations
- **OOP Design**: Separation of concerns across dedicated classes

---

## 👤 Author
Built as an intermediate Java DSA project.
