package graphpathfinder;

public class Edge implements Comparable<Edge> {
    public String destination;
    public int weight;

    public Edge(String destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.weight, other.weight);
    }

    @Override
    public String toString() {
        return destination + "(" + weight + "km)";
    }
}
