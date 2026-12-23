// Grid 90-Degree Clockwise Floor Plan Rotator
// Scenario
// Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.
// Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.
// Two-Step Rotation: First flip across main diagonal, then reverse each row left to right.
// Print: Display all 3 rotated rows.
// Problem Requirement
// Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.
// Sample Input
// Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Rotated 90 Clockwise:
// [7, 4, 1]
// [8, 5, 2]
// [9, 6, 3]


import java.util.*;

public class Clockwise90Degree {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();

      int[][] arr = new int[n][n];
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
          arr[i][j] = sc.nextInt();
        }
      }

      //Transpose
      for (int i = 0; i < n; i++) {
        for (int j = i + 1; j < n; j++) {
          int temp = arr[i][j];
          arr[i][j] = arr[j][i];
          arr[j][i] = temp;
        }
      }

      //Reverse every row
      for(int i=0; i<n; i++){
        for(int j=0; j<n/2; j++){
          int temp = arr[i][j];
          arr[i][j] = arr[i][n-j-1];
          arr[i][n-j-1] = temp;
        }
      }

      System.out.println("Rotated 90 Clockwise:");
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
          System.out.print(arr[i][j] + " ");
        }
        System.out.println();
      }

    }
}

