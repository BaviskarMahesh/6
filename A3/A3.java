package A3;

import java.util.*;

public class A3 {

    static int N;

    static int backtrackingSolutions = 0;
    static int branchBoundSolutions = 0;

    static boolean SHOW_STEPS = true;
    static boolean SHOW_FINAL_SOLUTIONS = true;
    static int MAX_PRINT = 10;

    //  BACKTRACKING 

    static void solveBacktracking(int[][] board, int col) {

         
        if (col >= N) {

            backtrackingSolutions++;

            // Print only limited final solutions
            if (SHOW_FINAL_SOLUTIONS &&
                    backtrackingSolutions <= MAX_PRINT) {

                System.out.println("\nBACKTRACKING SOLUTION "
                        + backtrackingSolutions);

                printBoard(board);
            }

            return;
        }

        // Try every row
        for (int row = 0; row < N; row++) {

            if (SHOW_STEPS)
                System.out.println("Trying Queen at Row "
                        + row + " Col " + col);

            if (isSafe(board, row, col)) {

                // Place queen
                board[row][col] = 1;

                if (SHOW_STEPS) {
                    System.out.println("Placed Queen at ("
                            + row + "," + col + ")");
                    printBoard(board);
                }

                // Recursive call
                solveBacktracking(board, col + 1);

                // Backtrack
                if (SHOW_STEPS)
                    System.out.println("Backtracking from ("
                            + row + "," + col + ")");

                board[row][col] = 0;

                if (SHOW_STEPS)
                    printBoard(board);
            }

            else {

                if (SHOW_STEPS)
                    System.out.println("Position (" + row
                            + "," + col + ") is NOT SAFE");
            }
        }
    }

    // ---------------- BRANCH & BOUND ----------------

    static boolean[] rows;
    static boolean[] upperDiagonal;
    static boolean[] lowerDiagonal;

    static void solveBranchBound(int[][] board, int col) {

        if (col >= N) {

            branchBoundSolutions++;

            if (SHOW_FINAL_SOLUTIONS &&
                    branchBoundSolutions <= MAX_PRINT) {

                System.out.println("\nBRANCH & BOUND SOLUTION "
                        + branchBoundSolutions);

                printBoard(board);
            }

            return;
        }

        for (int row = 0; row < N; row++) {

            if (SHOW_STEPS)
                System.out.println("Checking Row "
                        + row + " Col " + col);

            // Instant checking
            if (!rows[row]
                    && !lowerDiagonal[row + col]
                    && !upperDiagonal[N - 1 + col - row]) {

                // Place queen
                board[row][col] = 1;

                rows[row] = true;
                lowerDiagonal[row + col] = true;
                upperDiagonal[N - 1 + col - row] = true;

                if (SHOW_STEPS) {

                    System.out.println("Placed Queen at ("
                            + row + "," + col + ")");

                    printBoard(board);
                }

                solveBranchBound(board, col + 1);

                // Backtrack
                if (SHOW_STEPS)
                    System.out.println("Backtracking from ("
                            + row + "," + col + ")");

                board[row][col] = 0;

                rows[row] = false;
                lowerDiagonal[row + col] = false;
                upperDiagonal[N - 1 + col - row] = false;

                if (SHOW_STEPS)
                    printBoard(board);
            }

            else {

                if (SHOW_STEPS)
                    System.out.println("Position (" + row
                            + "," + col + ") is BLOCKED");
            }
        }
    }
    //SAFETY CHECK 

    static boolean isSafe(int[][] board, int row, int col) {

        // Left row
        for (int i = 0; i < col; i++) {

            if (board[row][i] == 1)
                return false;
        }

        // Upper diagonal
        for (int i = row, j = col;
             i >= 0 && j >= 0;
             i--, j--) {

            if (board[i][j] == 1)
                return false;
        }

        // Lower diagonal
        for (int i = row, j = col;
             i < N && j >= 0;
             i++, j--) {

            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    // ---------------- PRINT BOARD ----------------

    static void printBoard(int[][] board) {

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < N; j++) {

                if (board[i][j] == 1)
                    System.out.print("Q ");
                else
                    System.out.print(". ");
            }

            System.out.println();
        }

        System.out.println();
    }

    // ---------------- MAIN ----------------

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        N = sc.nextInt();

        // SMALL INPUT
        if (N <= 6) {

            SHOW_STEPS = true;
            SHOW_FINAL_SOLUTIONS = true;
        }

        // MEDIUM INPUT
        else if (N <= 8) {

            SHOW_STEPS = false;
            SHOW_FINAL_SOLUTIONS = true;

            System.out.println("\nMEDIUM INPUT MODE");
            System.out.println("Showing only final solutions.\n");
        }

        // LARGE INPUT
        else {

            SHOW_STEPS = false;
            SHOW_FINAL_SOLUTIONS = false;

            System.out.println("\nLARGE INPUT MODE");
            System.out.println("Showing only solution count and execution time.\n");
        }

        //  BACKTRACKING 

    
        System.out.println("USING BACKTRACKING");
       

        int[][] board1 = new int[N][N];

        long start1 = System.nanoTime();

        solveBacktracking(board1, 0);

        long end1 = System.nanoTime();

        // ---------------- BRANCH & BOUND  

       
        System.out.println("USING BRANCH & BOUND");
        int[][] board2 = new int[N][N];

        rows = new boolean[N];
        upperDiagonal = new boolean[2 * N - 1];
        lowerDiagonal = new boolean[2 * N - 1];

        long start2 = System.nanoTime();

        solveBranchBound(board2, 0);

        long end2 = System.nanoTime();

        // ---------------- FINAL RESULTS ----------------
        System.out.println("FINAL RESULTS");
        System.out.println("\nTotal Backtracking Solutions: "
                + backtrackingSolutions);

        System.out.println("Total Branch & Bound Solutions: "
                + branchBoundSolutions);

        System.out.println("\nBacktracking Time (ns): "
                + (end1 - start1));

        System.out.println("Branch & Bound Time (ns): "
                + (end2 - start2));

        sc.close();
    }
}