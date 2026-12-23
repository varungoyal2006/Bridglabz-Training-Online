import java.util.Scanner;

public class P6_University_Ending_Score_Honors_Standing_Converter_Scenario {

    public static String determineStanding(double m1, double m2, double m3, double score) {
        if (m1 < 40 || m2 < 40 || m3 < 40) {
            return "Fail";
        }
        if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            return "First Division with Distinction";
        }
        if (score >= 6.0) {
            return "First Division";
        }
        if (score >= 4.0) {
            return "Pass";
        }
        return "Fail";
    }

    public static void evaluateAndPrint(double m1, double m2, double m3) {
        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10.0;
        String standing = determineStanding(m1, m2, m3, score);

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter marks for 3 subjects: ");
            double m1 = scanner.nextDouble();
            double m2 = scanner.nextDouble();
            double m3 = scanner.nextDouble();
            evaluateAndPrint(m1, m2, m3);
        }
    }
}
