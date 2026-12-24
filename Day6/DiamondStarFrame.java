// Hollow Symmetrical Diamond Star Frame Printer
// Scenario
// Craft fair designer Maya stencils a neat 7-row symmetrical hollow diamond using '*' edges and blank inner spaces—widening from Row 1 to Row 4, then mirroring cleanly back down to Row 7.
// Print the full upper and lower halves using nested spacing and border rules.
// Symmetry: Half-height 4 builds 7 rows total (rows 1..4 up, 3..1 down).
// Hollow Edges: Only outer star borders print '*' while inner cells stay spaces.
// Problem Requirement
// Print a 7-row hollow symmetrical star diamond using nested repetitions.
// Sample Input
// Half Height: 4 (Total 7 rows)


import java.util.*;

public class DiamondStarFrame {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();

      //up
      for(int i=0; i<n; i++){
        if(i == 0){
          System.out.println(" ".repeat(n-i-1)+"*");
        }
        else{
          System.out.println(" ".repeat(n-i-1)+"*"+"  ".repeat(i)+"*");
        }
      }

      //down
      for(int i=n-2; i>=0; i--){
        if(i == 0){
          System.out.println(" ".repeat(n-i-1)+"*");
        }
        else{
          System.out.println(" ".repeat(n-i-1)+"*"+"  ".repeat(i)+"*");
        }
      }
    }
}
