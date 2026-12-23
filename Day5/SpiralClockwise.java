// Spiral Clockwise 3x3 Warehouse Shelf Walk
// Scenario
// Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.
// Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.
// Boundary Shrink: Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
// Output: Print all 9 visited bin numbers in spiral order.
// Problem Requirement
// Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.
// Sample Input
// 3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
// Sample Output
// Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

import java.util.*;

public class SpiralClockwise {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();

      int[][] arr = new int[n][n];
      for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
          arr[i][j] = sc.nextInt();
        }
      }

      ArrayList<Integer> res = new ArrayList<>();
      int top = 0;
      int bottom = 2;
      int left = 0;
      int right = 2;

      while(top <= bottom && left <= right){
        for(int i=left; i<=right; i++){
          res.add(arr[top][i]);
        }
        top++;
        for(int i=top; i<=bottom; i++){
          res.add(arr[i][right]);
        }
        right--;
        for(int i=right; i>=left; i--){
          res.add(arr[bottom][i]);
        }
        bottom--;
        for(int i=bottom; i>=top; i--){
          res.add(arr[i][left]);
        }
        left++;
      }

      for(int i=0; i<res.size(); i++){
        System.out.println(res.get(i));
      }

    }
}



