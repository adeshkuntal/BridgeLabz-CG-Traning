package Day1;

import java.util.*;

public class deliver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String zone = sc.next();
        int weight = sc.nextInt();
        boolean hazard = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        int rate = 0;

        if (zone.equals("N")) {
            rate = 12;
        }
        if (zone.equals("S")) {
            rate = 15;
        }
        if (zone.equals("W")) {
            rate = 14;
        }
        if (zone.equals("E")) {
            rate = 18;
        }

        double base_Charge = weight * rate;
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = base_Charge * 0.10;
        }

        if (hazard) {
            base_Charge += 500;
        }

        double total = base_Charge + heavyFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println(base_Charge);
        System.out.println(heavyFee);
        System.out.println(total);

        sc.close();
    }
}