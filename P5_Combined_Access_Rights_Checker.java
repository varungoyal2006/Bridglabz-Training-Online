import java.util.Scanner;

public class P5_Combined_Access_Rights_Checker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int code = sc.nextInt();
        int remaining = code;

        String delete = "No";
        String edit = "No";
        String view = "No";

        if (remaining >= 4) {
            delete = "Yes";
            remaining -= 4;
        }
        if (remaining >= 2) {
            edit = "Yes";
            remaining -= 2;
        }
        if (remaining >= 1) {
            view = "Yes";
            remaining -= 1;
        }

        System.out.println("Code " + code + " -> View: " + view + " | Edit: " + edit + " | Delete: " + delete);

        sc.close();
    }
}
