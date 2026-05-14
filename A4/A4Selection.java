package A4;

import java.util.*;

public class A4Selection {

    // Selection Sort Function
    static void selectionSort(int marks[], int n) {
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // Find minimum element in remaining array
            for (int j = i + 1; j < n; j++) {

                if (marks[j] < marks[minIndex]) {
                    minIndex = j;
                }
            }

         
            int temp = marks[i];
            marks[i] = marks[minIndex];
            marks[minIndex] = temp;

            // Print array after every pass
            System.out.println("\nPass " + (i + 1) + ":");

            for (int k = 0; k < n; k++) {
                System.out.print(marks[k] + " ");
            }

            System.out.println();
        }
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Selection Sort Using Student Marks =====");

        // Input number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        int marks[] = new int[n];

        // Input marks
        System.out.println("Enter student marks:");

        for (int i = 0; i < n; i++) {

            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
 
        System.out.println("\nOriginal Marks:");

        for (int i = 0; i < n; i++) {
            System.out.print(marks[i] + " ");
        }
        selectionSort(marks, n);
        System.out.println("\n===== Sorted Marks (Ascending Order) =====");

        for (int i = 0; i < n; i++) {
            System.out.print(marks[i] + " ");
        }
        
/*Time Complexity:

Best Case    : O(N^2)
Average Case : O(N^2)
Worst Case   : O(N^2) */
        sc.close();
    }
}

 