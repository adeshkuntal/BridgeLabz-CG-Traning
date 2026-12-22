import java.util.*;

public class TrainArrivalTime {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int hour = sc.nextInt();
      int min = sc.nextInt();
      int duration = sc.nextInt();

      int Minutes = (hour * 60 + min) + duration;
      int Days_ahead = Minutes / 1440;
      int remain_time = Minutes % 1440;

      int arrival_hour = remain_time / 60;
      int arrival_min = remain_time % 60;

      System.out.printf("Arrival Time: %02d:%02d (+%d day)",arrival_hour,arrival_min,Days_ahead);
    }
}

