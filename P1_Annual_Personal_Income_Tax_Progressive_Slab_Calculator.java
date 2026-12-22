import java.util.Scanner;

public class P1_Annual_Personal_Income_Tax_Progressive_Slab_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Annual Taxable Income: ");
        double income = sc.nextDouble();

        double baseTax = 0;

        if (income > 1200000) {
            baseTax = 20000 + 50000 + (income - 1200000) * 0.15;
        }
        else if (income > 700000) {
            baseTax = 20000 + (income - 700000) * 0.10;
        }
        else if (income > 300000) {
            baseTax = (income - 300000) * 0.05;
        }

        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax: Rs " + baseTax);
        System.out.println("Cess (4%): Rs " + cess);
        System.out.println("Total Tax: Rs " + totalTax);
        System.out.println("Net Take-Home: Rs " + netIncome);

        sc.close();
    }
}