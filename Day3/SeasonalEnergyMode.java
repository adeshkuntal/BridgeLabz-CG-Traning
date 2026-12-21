
import java.util.*;

public class SeasonalEnergyMode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String season = sc.next();
        int temp = sc.nextInt();

        if (season.equals("S")) {
            if (temp > 28) {
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: High Cool");
            }
            else if (temp >= 23 && temp <= 28) {
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Eco Cool");
            }
            else {
                System.out.println("Season: Summer | Temp: " + temp + " C -> Mode: Fan Only");
            }
        }
        else {
            if (temp < 16) {
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: High Heat");
            }
            else if (temp >= 16 && temp <= 22) {
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Eco Heat");
            }
            else {
                System.out.println("Season: Winter | Temp: " + temp + " C -> Mode: Fan Only");
            }
        }
    }
}
