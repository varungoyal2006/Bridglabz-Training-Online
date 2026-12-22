import java.util.Scanner;

public class P1_Three_Digit_Special_Arm_Strong_Number_Spotter {
    public static boolean helper(int num) {
        int total = num;
        int afterOperation = 0;
        int count = 0;
        while(num > 0) {
            count++;
            num = num / 10;
        }
        num = total;
        while(num > 0) {
            int digit = num % 10;
            afterOperation += Math.pow(digit, count);
            num = num / 10;
        }
        return total == afterOperation;
    }
    public static void main(String[] args) {
        int[] arr = new int[3];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the three digits to check: ");
        for(int i = 0; i < 3; i++) {
            arr[i] = sc.nextInt();
        }


        for(int i = 0; i < 3; i++) {
            boolean result = helper(arr[i]);
            System.out.print(arr[i] + " -> ");
            if(result) {
                System.out.println(" Special Match");
            } else {
                System.out.println(" Regular");
            }
        }

    }
}
