import java.util.*;

public class DeliveryPriorityScore {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      boolean Fragile = sc.nextBoolean();
      boolean Perishable = sc.nextBoolean();
      boolean Express = sc.nextBoolean();
      int dist = sc.nextInt();

      int rating = 0;
      if(Fragile) rating += 40;
      if(Perishable) rating += 50;
      if(Express) rating += 30;
      
      if(dist > 200) rating += 20;

      String tier = (rating >= 80) ? "Tier-1 Urgent" : 
                    (rating > 40 && rating < 79) ? "Tier-2 Fast" :
                    (rating < 40) ? "Tier-3 Standard" : "Very low rating";

      System.out.printf("Priority Score: %d | Tier: %s", rating,tier);
      
    }
}

