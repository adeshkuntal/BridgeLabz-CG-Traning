import java.util.*;

public class LoanApproval {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int score = sc.nextInt();
      int income = sc.nextInt();
      int debt = sc.nextInt();
      String res = (score < 600) ? "Rejected" : 
                   (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) ? "Approved : Standard 11.5%" :
                   (score >= 750 && debt <= 40) ? "Approved : Prime 9.0%" : "Loan Decision : Manual Review";
      System.out.println(res);
    }
}