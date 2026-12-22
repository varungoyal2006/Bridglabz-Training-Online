import java.util.Scanner;

public class P3_Calendar_Next_Day_Date_Rollover_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Day: ");
        int day = sc.nextInt();

        System.out.println("Enter Month: ");
        int month = sc.nextInt();

        System.out.println("Enter Year: ");
        int year = sc.nextInt();

        int daysInMonth = 0;

        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                daysInMonth = 31;
                break;

            case 4, 6, 9, 11:
                daysInMonth = 30;
                break;

            case 2:
                if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                    daysInMonth = 29;
                }
                else {
                    daysInMonth = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                return;
        }

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid Date");
            return;
        }

        if (day < daysInMonth) {
            day++;
        }
        else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            }
            else {
                month++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);

        sc.close();
    }
}