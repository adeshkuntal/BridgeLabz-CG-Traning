// Bank Deposit Batch Multi-Rule Filter With Early Abort
// Scenario
// Auditor Rekha checks a deposit log ([500, 0, 1200, 99999, 300], where 0 = canceled slip to skip and 99999 = emergency freeze code). Skip canceled 0 slips cleanly, and halt the entire audit immediately if emergency code 99999 shows up.
// Print every counted slip, skipped canceled slips, freeze warning, and total valid cash audited before the freeze.
// 1. Canceled Skip: Skip 0 entries cleanly.
// 2. Emergency Halt: Stop processing completely upon seeing 99999.
// Problem Requirement
// Process deposit amounts while skipping 0 entries and aborting completely on sentinel 99999.
// Sample Input
// Deposits (Rs): [500, 0, 1200, 99999, 300]
// Sample Output
// Skipped canceled slip
// Emergency freeze triggered!
// Audited Valid Total: Rs 1700



import java.util.*;
public class BankDeposit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {500, 0, 1200, 99999, 300};

        int n = arr.length;
        int total = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (arr[i] == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            System.out.println("Counted slip: Rs " + arr[i]);
            total += arr[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}
