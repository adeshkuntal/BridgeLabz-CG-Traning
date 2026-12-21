import java.util.*;

public class WaterSupplyBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int usage = sc.nextInt();

        int charge = 0;
        double levy = 0;

        if (usage <= 20) {
            charge = usage * 15;
        }

        if (usage > 20) {
            charge = 20 * 15;
            charge += (Math.min(usage, 50) - 20) * 28;
        }

        if (usage > 50) {
            charge += (usage - 50) * 42;
        }

        if (usage > 60) {
            levy = (charge * 12.0) / 100;
        }

        System.out.printf(
            "Usage Charge : %d | Levy (12%%) : %.2f | Total : %.2f",
            charge, levy, charge + levy
        );
    }
}
