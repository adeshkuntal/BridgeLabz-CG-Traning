public class incomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int income = sc.nextInt();
        double baseTax = 0;

        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.println(baseTax);
        System.out.println(cess);
        System.out.println(totalTax);
        System.out.println(netIncome);
    }
}
