// Terrain Map Saddle-Point Lookout Spotter
// Scenario
// Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.
// Check each row's minimum value and verify whether that exact cell is also the maximum in its column.
// Dual Condition: Cell must be minimum in its row and maximum in its column.
// Output: Print the value and 1-based row/column position.
// Problem Requirement
// Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.
// Sample Inp
// Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
// Sample Output
// Saddle Point: 15 at (Row 3, Col 1)

import java.util.*;

public class SaddlePoint {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();

      int[][] arr = new int[n][n];
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
          arr[i][j] = sc.nextInt();
        }
      }

      int saddle = 0;
      String res = "";
      for (int i = 0; i < n; i++) {
        int min = arr[i][0];
        int col = 0;
        for (int j = 1; j < n; j++) {
          if(arr[i][j] < min){
            min = arr[i][j];
            col = j;
          }
        }

        int temp = min;
        for (int j = 0; j < n; j++) {
          temp = Math.max(temp,arr[j][col]);
        }

        if(temp == min){
          saddle = min;
          res = "Row"+(i+1)+", "+"Col"+(col+1);
        }
      }

      System.out.printf("Saddle Point: %d at (%s)", saddle,res);

    }
}
