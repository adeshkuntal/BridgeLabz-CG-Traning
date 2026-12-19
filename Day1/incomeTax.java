package Day1;

import java.util.*;

public class incomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int income = sc.nextInt();
        double base_tax = 0;

        if (income > 300000) {
            base_tax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            base_tax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            base_tax += (income - 1200000) * 0.15;
        }

        double cess = base_tax * 0.04;
        double total_tax = base_tax + cess;
        double netIncome = income - total_tax;

        System.out.println("base tax :" + base_tax);
        System.out.println("cess :" + cess);
        System.out.println("total tax :" + total_tax);
        System.out.println("net income :" + netIncome);

        sc.close();
    }
}
