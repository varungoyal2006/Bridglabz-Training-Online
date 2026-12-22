import java.util.Scanner;
public class P7_Road_Trip_Fuel_Cost_and_Split_Per_Friend_Estimator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double dist, mil, price, friends;

        System.out.println("Distance: ");
        dist = sc.nextDouble();
        System.out.println("Milege: ");
        mil = sc.nextDouble();
        System.out.println("Price: ");
        price = sc.nextDouble();
        System.out.println("Friends: ");
        friends = sc.nextDouble();

        double fuelNeeded = dist / mil;
        double fuelCost = fuelNeeded * price;
        double shareHead = fuelCost / friends;

        System.out.println("Fuel Needed: " + fuelNeeded);
        System.out.println("Total Fuel Cost Rs: " + fuelCost);
        System.out.println("Share Per Head: " + shareHead);
    }
}
