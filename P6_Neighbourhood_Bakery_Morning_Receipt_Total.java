import java.util.Scanner;

public class P6_Neighbourhood_Bakery_Morning_Receipt_Total {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of Loaves: ");
        int loaves = sc.nextInt();

        System.out.println("Enter number of Butter Buns: ");
        int buns = sc.nextInt();

        double loafTotal = loaves * 40;
        double bunTotal = buns * 15;
        double bagFee = 5;

        double total = loafTotal + bunTotal + bagFee;

        System.out.println("Bread Loaves (" + loaves + " x Rs 40): Rs " + loafTotal);
        System.out.println("Butter Buns (" + buns + " x Rs 15): Rs " + bunTotal);
        System.out.println("Carry Bag Fee: Rs " + bagFee);
        System.out.println("Total Payable: Rs " + total);

        sc.close();
    }
}