import java.util.*;

public class UniversityScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sub1 = sc.nextInt();
        int sub2 = sc.nextInt();
        int sub3 = sc.nextInt();

        double percentage = (sub1 + sub2 + sub3) / 3.0;
        double score = percentage / 10.0;

        if (score >= 8.5 && (sub1 >= 50 && sub2 >= 50 && sub3 >= 50)) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f | Standing: First Division with Distinction", percentage, score);
        }
        else if (score >= 6.0) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f | Standing: First Division", percentage, score);
        }
        else if (score >= 4.0) {
            System.out.printf("Percentage: %.2f%% | Score: %.2f | Standing: Pass", percentage, score);
        }
        else {
            System.out.println("Fail");
        }
    }
}

