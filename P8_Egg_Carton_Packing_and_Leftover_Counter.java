import java.util.Scanner;

public class P8_Egg_Carton_Packing_and_Leftover_Counter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalEggs = 0;
        System.out.print("Total Eggs Collected: ");
        totalEggs = sc.nextInt();

        int fullTray = totalEggs / 12;
        int leftOver = totalEggs % 12;

        System.out.println("Total Eggs: " + totalEggs);
        System.out.println("Full Trays: " +  fullTray);
        System.out.println("Leftover Eggs: " + leftOver);
    }
}
