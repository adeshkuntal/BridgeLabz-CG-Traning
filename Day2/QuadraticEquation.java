import java.util.*;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double dis = (b * b) - (4 * a * c);

        if (dis > 0) {
            double root1 = (-b + Math.sqrt(dis)) / (2 * a);
            double root2 = (-b - Math.sqrt(dis)) / (2 * a);
            System.out.println("Discriminant : "+ dis);
            System.out.println("Roots are : " + root1 + ", " + root2);

        }
        else if (dis == 0) {
            double root = -b / (2 * a);
            System.out.println("Discriminant : "+ dis);
            System.out.println("Repeated root : "+ root);

        }
        else {
            System.out.println("No real roots exist");
        }

        sc.close();
    }
}