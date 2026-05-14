 package A4;
import java.util.*;
public class A4Kruskal {

    static int V = 5;

    // Edge class
    static class Edge implements Comparable<Edge> {

        int source;
        int destination;
        int weight;

        Edge(int s, int d, int w) {

            source = s;
            destination = d;
            weight = w;
        }

        // Sort edges by weight
        public int compareTo(Edge other) {

            return this.weight - other.weight;
        }
    }

    // Find parent
    static int find(int parent[], int vertex) {

        if (parent[vertex] == vertex)
            return vertex;

        return find(parent, parent[vertex]);
    }

    // Union operation
    static void union(int parent[],
                      int x,
                      int y) {

        int xParent = find(parent, x);
        int yParent = find(parent, y);

        parent[xParent] = yParent;
    }

    public static void main(String[] args) {

        String areas[] = {
                "Shivajinagar",
                "Kothrud",
                "Swargate",
                "Katraj",
                "Hadapsar"
        };

        ArrayList<Edge> edges = new ArrayList<>();

        /*
                Electric Pole Installation Cost
        */

        edges.add(new Edge(0, 1, 4)); // Shivajinagar-Kothrud
        edges.add(new Edge(0, 2, 2)); // Shivajinagar-Swargate
        edges.add(new Edge(1, 2, 1)); // Kothrud-Swargate
        edges.add(new Edge(1, 3, 5)); // Kothrud-Katraj
        edges.add(new Edge(2, 3, 3)); // Swargate-Katraj
        edges.add(new Edge(2, 4, 8)); // Swargate-Hadapsar
        edges.add(new Edge(3, 4, 2)); // Katraj-Hadapsar

        // Sort edges
        Collections.sort(edges);

        int parent[] = new int[V];

        // Initially each node is parent of itself
        for (int i = 0; i < V; i++) {

            parent[i] = i;
        }

        int totalCost = 0;

        System.out.println(
                "===== Kruskal MST For Pune Electric Wiring =====\n");

        System.out.println(
                "Selected Connections:\n");

        // Process all edges
        for (Edge edge : edges) {

            int sourceParent =
                    find(parent, edge.source);

            int destinationParent =
                    find(parent, edge.destination);

            // If no cycle formed
            if (sourceParent != destinationParent) {

                union(parent,
                        sourceParent,
                        destinationParent);

                totalCost += edge.weight;

                System.out.println(
                        areas[edge.source]
                                + " ---- "
                                + areas[edge.destination]
                                + " = "
                                + edge.weight
                                + " km");
            }
        }

        System.out.println(
                "\nMinimum Total Wiring Cost = "
                        + totalCost
                        + " km");

    }
}
/*
Time Complexity:O(E log E) Space ComplexityO(V) */