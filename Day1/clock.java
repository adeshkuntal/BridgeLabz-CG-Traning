package Day1;

import java.util.*;

public class clock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int min = sc.nextInt();

        double hour_angle = (hour % 12) * 30 + min * 0.5;
        double min_angle = min * 6;

        double diff = Math.abs(hour_angle - min_angle);

        if (diff > 180) {
            diff = 360 - diff;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + min + " -> " + diff + " degrees");

        sc.close();
    }
}