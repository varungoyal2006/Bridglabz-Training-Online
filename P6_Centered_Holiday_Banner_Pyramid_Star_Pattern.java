import java.util.Scanner;

public class P6_Centered_Holiday_Banner_Pyramid_Star_Pattern {
    public static void main(String[] args) {
        int rows = 0;
        Scanner sc = new Scanner(System.in);
        rows = sc.nextInt();

        for(int i = 1; i <= rows; i++) {
            for(int j = 0; j < (rows - i); j++) {
                System.out.print(" ");
            }
            int num = (2 * i) - 1;
            for(int j = 0; j < num; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
