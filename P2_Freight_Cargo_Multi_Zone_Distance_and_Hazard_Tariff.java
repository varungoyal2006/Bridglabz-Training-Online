import java.util.Scanner;

public class P2_Freight_Cargo_Multi_Zone_Distance_and_Hazard_Tariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone: ");
        String zone = sc.nextLine();

        System.out.println("Enter Weight: ");
        int weight = sc.nextInt();

        System.out.println("Hazardous: ");
        boolean hazard = sc.nextBoolean();

        System.out.println("Priority: ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case "N":
                rate = 12;
                break;

            case "S":
                rate = 15;
                break;

            case "E":
                rate = 18;
                break;

            case "W":
                rate = 14;
                break;

            default:
                System.out.println("Invalid Zone");
                return;
        }

        double zoneCharge = rate * weight;
        double heavy = 0;
        double hazardFees = 0;

        if (weight > 50) {
            heavy = zoneCharge * 0.10;
        }

        if (hazard) {
            hazardFees = 500;
        }

        double total = zoneCharge + heavy + hazardFees;

        if (priority) {
            total *= 1.25;
        }

        System.out.println("Zone Base Charge: Rs " + zoneCharge);
        System.out.println("Heavy Fee (10%): Rs " + heavy);
        System.out.println("Hazard Escort Fee: Rs " + hazardFees);
        System.out.println("Priority Total: Rs " + total);

        sc.close();
    }
}