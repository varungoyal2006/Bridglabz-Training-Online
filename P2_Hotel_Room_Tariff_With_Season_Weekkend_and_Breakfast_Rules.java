import java.util.Scanner;

public class P2_Hotel_Room_Tariff_With_Season_Weekkend_and_Breakfast_Rules {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String roomType = sc.next();
        int nights = sc.nextInt();
        String isPeak = sc.next();
        String isWeekend = sc.next();
        String hasBreakfast = sc.next();

        double baseRate = 0;
        switch (roomType.toUpperCase()) {
            case "S":
                baseRate = 2500;
                break;
            case "D":
                baseRate = 4000;
                break;
            case "U":
                baseRate = 7000;
                break;
            default:
                System.out.println("Invalid room type");
                sc.close();
                return;
        }

        double nightlyRate = baseRate;
        if (isPeak.equalsIgnoreCase("Yes")) {
            nightlyRate += baseRate * 0.25;
        }

        if (isWeekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500;
        }
        if (hasBreakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}
