import java.util.*;

public class HotelTariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Room = sc.next();
        int Nights = sc.nextInt();
        boolean Season = sc.nextBoolean();
        boolean Weekend = sc.nextBoolean();
        boolean Breakfast = sc.nextBoolean();

        int base = 0;
        if (Room.equals("S")) {
            base = 2500;
        }
        else if (Room.equals("D")) {
            base = 4000;
        }
        else if (Room.equals("U")) {
            base = 7000;
        }
        else {
          System.out.println("Invalid Room Type");
        }

        int rate = base;
        if (Season) {
            rate += base * 0.25;
        }
        if (Weekend) {
            rate += 500;
        }
        if (Breakfast) {
            rate += 350;
        }

        int total = rate * Nights;

        System.out.println("Nightly Rate : "+ rate);
        System.out.println("Night Total : "+ Nights+","+total);

        sc.close();
    }
}