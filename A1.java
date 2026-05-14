import java.util.*;

public class A1 {

    static boolean ANIMATION = true;
    static int DELAY = 200;

    static char[][] maze = {
            {'S', '.', '.', '.', '.', '#'},
            {'.', '#', '#', '.', '#', '.'},
            {'.', '.', '.', '.', '#', '.'},
            {'#', '.', '#', '.', '.', '.'},
            {'.', '.', '.', '#', '.', '.'},
            {'.', '#', '.', '.', '.', 'E'}
    };

    static int R = maze.length;
    static int C = maze[0].length;

    static int[] dxBFS = {0, 0, 1, -1};
    static int[] dyBFS = {1, -1, 0, 0};

    static int[] dxDFS = {1, 0, 0, -1};
    static int[] dyDFS = {0, -1, 1, 0};

    static boolean[][] visitedBFS, visitedDFS;
    static int bfsCount = 0, dfsCount = 0;

    static class Node {
        int x, y;
        Node parent;
        Node(int x, int y, Node p) {
            this.x = x;
            this.y = y;
            this.parent = p;
        }
    }

    static Queue<Node> queue;
    static Node bfsEnd;
    static List<Node> dfsFinalPath;

    public static void main(String[] args) throws Exception {

        System.out.println("\n===== BFS EXPLORATION =====\n");
        reset();
        ANIMATION = true;
        bfsExplore();

        System.out.println("\n===== BFS FINAL PATH =====\n");
        animateBFSPath();
        printBFSCoordinates();

        System.out.println("\n===== DFS EXPLORATION =====\n");
        reset();
        ANIMATION = true;
        dfsExplore();

        System.out.println("\n===== DFS FINAL PATH =====\n");
        animateDFSPath();
        printDFSCoordinates();

        measurePerformance();
    }

    static void reset() {
        visitedBFS = new boolean[R][C];
        visitedDFS = new boolean[R][C];
        queue = new LinkedList<>();
        bfsEnd = null;
        dfsFinalPath = new ArrayList<>();
        bfsCount = dfsCount = 0;
    }

    static void bfsExplore() throws Exception {
        queue.add(new Node(0, 0, null));
        visitedBFS[0][0] = true;
        bfsRecursive();
    }

    static void bfsRecursive() throws Exception {
        if (queue.isEmpty()) return;

        Node cur = queue.poll();
        bfsCount++;

        if (ANIMATION)
            showCurrent(cur.x, cur.y);

        if (maze[cur.x][cur.y] == 'E') {
            bfsEnd = cur;
            return;
        }

        for (int i = 0; i < 4; i++) {
            int nx = cur.x + dxBFS[i];
            int ny = cur.y + dyBFS[i];
            if (safe(nx, ny, visitedBFS)) {
                visitedBFS[nx][ny] = true;
                queue.add(new Node(nx, ny, cur));
            }
        }

        bfsRecursive();
    }

    static void dfsExplore() throws Exception {
        dfsRecursive(0, 0, new ArrayList<>());
    }

    static boolean dfsRecursive(int x, int y, List<Node> path) throws Exception {
        if (!safe(x, y, visitedDFS)) return false;

        visitedDFS[x][y] = true;
        dfsCount++;

        Node node = new Node(x, y, null);
        path.add(node);

        if (ANIMATION)
            showCurrent(x, y);

        if (maze[x][y] == 'E') {
            dfsFinalPath = new ArrayList<>(path);
            return true;
        }

        for (int i = 0; i < 4; i++) {
            if (dfsRecursive(x + dxDFS[i], y + dyDFS[i], path))
                return true;
        }

        path.remove(path.size() - 1);
        return false;
    }

    static void showCurrent(int x, int y) throws Exception {
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (i == x && j == y)
                    System.out.print("@ ");
                else
                    System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
        Thread.sleep(DELAY);
    }

    static void animateBFSPath() throws Exception {
        Stack<Node> st = new Stack<>();
        Node t = bfsEnd;
        while (t != null) {
            st.push(t);
            t = t.parent;
        }

        boolean[][] path = new boolean[R][C];
        while (!st.isEmpty()) {
            Node n = st.pop();
            path[n.x][n.y] = true;
            printPath(path);
            Thread.sleep(DELAY);
        }
    }

    static void animateDFSPath() throws Exception {
        boolean[][] path = new boolean[R][C];
        for (Node n : dfsFinalPath) {
            path[n.x][n.y] = true;
            printPath(path);
            Thread.sleep(DELAY);
        }
    }

    static void printPath(boolean[][] path) {
        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                if (path[i][j]) System.out.print("* ");
                else System.out.print(maze[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void printBFSCoordinates() {
        System.out.println("BFS Path:");
        Stack<Node> st = new Stack<>();
        Node t = bfsEnd;
        while (t != null) {
            st.push(t);
            t = t.parent;
        }
        while (!st.isEmpty()) {
            Node n = st.pop();
            System.out.print("(" + n.x + "," + n.y + ") ");
        }
        System.out.println("\nNodes explored by BFS: " + bfsCount);
    }

    static void printDFSCoordinates() {
        System.out.println("DFS Path:");
        for (Node n : dfsFinalPath)
            System.out.print("(" + n.x + "," + n.y + ") ");
        System.out.println("\nNodes explored by DFS: " + dfsCount);
    }

    static void measurePerformance() throws Exception {
        System.out.println("\n===== PERFORMANCE (NO ANIMATION) =====");

        ANIMATION = false;

        reset();
        long bfsStart = System.nanoTime();
        bfsExplore();
        long bfsTime = System.nanoTime() - bfsStart;
        int bfsNodes = bfsCount;

        reset();
        long dfsStart = System.nanoTime();
        dfsExplore();
        long dfsTime = System.nanoTime() - dfsStart;
        int dfsNodes = dfsCount;

        System.out.println("BFS Time (ns): " + bfsTime);
        System.out.println("DFS Time (ns): " + dfsTime);
        System.out.println("BFS Nodes Explored: " + bfsNodes);
        System.out.println("DFS Nodes Explored: " + dfsNodes);
    }

    static boolean safe(int x, int y, boolean[][] visited) {
        return x >= 0 && y >= 0 && x < R && y < C &&
               maze[x][y] != '#' && !visited[x][y];
    }
}