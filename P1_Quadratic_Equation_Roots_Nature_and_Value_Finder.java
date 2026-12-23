import java.util.Scanner;
public class P1_Quadratic_Equation_Roots_Nature_and_Value_Finder {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a, b, c;
        System.out.println("Enter the coefficients: ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        double dis = b * b - 4 * a * c;

        System.out.printf("Discriminant %.2f%n", dis);

        if(dis > 0) {
            double root1 = (-b + Math.sqrt(dis)) / (2 * a);
            double root2 = (-b - Math.sqrt(dis)) / (2 * a);

            System.out.println("First root: " + root1);
            System.out.println("Second root: " + root2);
        }
        else if(dis == 0) {
            double root1 = -b / (2 * a);
            System.out.println("One repeated root: " + root1);
        }
        else {
            System.out.println("Complex (No Real Roots");
        }
    }
}
