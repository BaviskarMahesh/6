package A2;

import java.util.*;

class Node implements Comparable<Node> {
    int[][] board;
    int g, h, f;
    int zeroRow, zeroCol;
    Node parent;
    String moveMade; // Added to track which direction was moved

    public Node(int[][] board, int g, int[][] goal, Node parent, String moveMade) {
        this.board = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.board[i][j] = board[i][j];
                if (board[i][j] == 0) {
                    zeroRow = i;
                    zeroCol = j;
                }
            }
        }
        this.g = g;
        this.h = calculateHeuristic(this.board, goal);
        this.f = this.g + this.h;
        this.parent = parent;
        this.moveMade = moveMade;
    }

    private int calculateHeuristic(int[][] current, int[][] goal) {
        int count = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (current[i][j] != 0 && current[i][j] != goal[i][j]) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.f, other.f);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Node))
            return false;
        return Arrays.deepEquals(this.board, ((Node) obj).board);
    }

    @Override
    public int hashCode() {
        return Arrays.deepHashCode(this.board);
    }
}

public class A2 {
    private static final String[] DIR_NAMES = { "UP", "DOWN", "LEFT", "RIGHT" };
    private static final int[][] DIRECTIONS = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    public static void solve(int[][] start, int[][] goal) {
        PriorityQueue<Node> openList = new PriorityQueue<>();
        Set<String> closedList = new HashSet<>();

        Node root = new Node(start, 0, goal, null, "START");
        openList.add(root);

        System.out.println("--- Starting A* Search ---\n");

        while (!openList.isEmpty()) {
            // Pick the node with the lowest f(n)
            Node current = openList.poll();

            System.out.println("Exploring Node with min f(n)=" + current.f + " (Direction: " + current.moveMade + ")");
            printBoard(current.board);

            if (current.h == 0) {
                System.out.println("GOAL REACHED!");
                System.out.println("\n--- Final Solution Path ---");
                printPath(current);
                return;
            }

            closedList.add(Arrays.deepToString(current.board));

            System.out.println("Generating possible moves from here:");
            for (int i = 0; i < DIRECTIONS.length; i++) {
                int newRow = current.zeroRow + DIRECTIONS[i][0];
                int newCol = current.zeroCol + DIRECTIONS[i][1];

                if (newRow >= 0 && newRow < 3 && newCol >= 0 && newCol < 3) {
                    int[][] nextBoard = copyBoard(current.board);
                    nextBoard[current.zeroRow][current.zeroCol] = nextBoard[newRow][newCol];
                    nextBoard[newRow][newCol] = 0;

                    Node neighbor = new Node(nextBoard, current.g + 1, goal, current, DIR_NAMES[i]);

                    if (!closedList.contains(Arrays.deepToString(neighbor.board))) {
                        System.out.println(" > Move " + DIR_NAMES[i] + " results in f(n)=" + neighbor.f + " (g="
                                + neighbor.g + ", h=" + neighbor.h + ")");
                        openList.add(neighbor);
                    }
                }
            }
            System.out.println("-------------------------------------------\n");
        }
    }

    private static int[][] copyBoard(int[][] original) {
        int[][] copy = new int[3][3];
        for (int i = 0; i < 3; i++)
            copy[i] = original[i].clone();
        return copy;
    }

    private static void printBoard(int[][] board) {
        for (int[] row : board) {
            System.out.println(Arrays.toString(row));
        }
    }

    private static void printPath(Node node) {
        if (node == null)
            return;
        printPath(node.parent);
        System.out.println("Step " + node.g + ": Move " + node.moveMade);
        printBoard(node.board);
        System.out.println();
    }

    public static void main(String[] args) {
        int[][] start = { { 1, 2, 3 }, { 0, 4, 6 }, { 7, 5, 8 } };
        int[][] goal = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 0 } };
        solve(start, goal);
    }
}