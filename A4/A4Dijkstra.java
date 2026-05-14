package A4;

import java.util.*;

public class A4Dijkstra {

    static final int INF = 99999;

    // Find minimum distance vertex
    static int findMinVertex(int dist[],
            boolean visited[],
            int V) {

        int minVertex = -1;

        for (int i = 0; i < V; i++) {
            if (!visited[i] &&
                    (minVertex == -1
                            || dist[i] < dist[minVertex])) {

                minVertex = i;
            }
        }
        return minVertex;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String areas[] = {
                "Shivajinagar",
                "Kothrud",
                "Swargate",
                "Katraj",
                "Hadapsar"
        };

        int V = areas.length;

        // Graph Matrix
        int graph[][] = {

                // SHI KO SW KA HA

                { 0, 4, 2, 0, 0 }, // Shivajinagar
                { 4, 0, 1, 5, 10 }, // Kothrud
                { 2, 1, 0, 3, 8 }, // Swargate
                { 0, 5, 3, 0, 2 }, // Katraj
                { 0, 10, 8, 2, 0 } // Hadapsar
        };

        System.out.println("===== Pune Navigation System =====\n");

        // Display Areas
        for (int i = 0; i < V; i++) {

            System.out.println(i + " -> " + areas[i]);
        }

        // Source input
        System.out.print("\nEnter Source Area Number: ");
        int source = sc.nextInt();

        // Destination input
        System.out.print("Enter Destination Area Number: ");
        int destination = sc.nextInt();

        int dist[] = new int[V];
        boolean visited[] = new boolean[V];
        int parent[] = new int[V];

        // Initialization
        for (int i = 0; i < V; i++) {

            dist[i] = INF;
            parent[i] = -1;
        }

        dist[source] = 0;

        // Dijkstra Algorithm
        for (int i = 0; i < V - 1; i++) {

            int minVertex = findMinVertex(dist, visited, V);

            visited[minVertex] = true;

            System.out.println("\nCurrently Visiting: "
                    + areas[minVertex]);

            // Explore neighbors
            for (int j = 0; j < V; j++) {

                if (graph[minVertex][j] != 0
                        && !visited[j]
                        && dist[minVertex]
                                + graph[minVertex][j] < dist[j]) {

                    dist[j] = dist[minVertex]
                            + graph[minVertex][j];

                    parent[j] = minVertex;

                    System.out.println(
                            "Updated Path: "
                                    + areas[source]
                                    + " -> "
                                    + areas[j]
                                    + " = "
                                    + dist[j]
                                    + " km");
                }
            }
        }

        // Final Shortest Distance
        System.out.println("\n===== SHORTEST PATH =====");

        System.out.println("Source      : "
                + areas[source]);

        System.out.println("Destination : "
                + areas[destination]);

        System.out.println("Minimum Distance : "
                + dist[destination]
                + " km");

        // Print Path
        System.out.print("Path : ");

        printPath(parent, destination, areas);

        sc.close();
    }

    static void printPath(int parent[],
            int current,
            String areas[]) {

        if (current == -1)
            return;
        if (parent[current] == -1) {
            System.out.print(areas[current]);
            return;
        }
        printPath(parent,
                parent[current],
                areas);

        System.out.print(" -> " + areas[current]);
    }
}
/*
 * Time Complexity:
 * O(V^2)
 */