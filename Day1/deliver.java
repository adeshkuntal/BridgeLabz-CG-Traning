import java.util.*;

public class deliver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String zone = sc.next();
        int weight = sc.nextInt();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        double rate = 0;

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

        double baseCharge = weight * rate;
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous) {
            baseCharge += 500;
        }

        double total = baseCharge + heavyFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.println(baseCharge);
        System.out.println(heavyFee);
        System.out.println(total);

        sc.close();
    }
}