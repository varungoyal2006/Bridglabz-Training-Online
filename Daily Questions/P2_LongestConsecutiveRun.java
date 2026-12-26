import java.util.Arrays;

public class P2_LongestConsecutiveRun {
    public static void main(String[] args) {
        int[] numbers = {100, 4, 200, 1, 3, 2};

        Arrays.sort(numbers);

        int count = 1;
        int maxCount = 1;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] == numbers[i - 1]) {
                continue;
            }

            if (numbers[i] == numbers[i - 1] + 1) {
                count++;
            } else {
                count = 1;
            }

            maxCount = Math.max(maxCount, count);
        }

        System.out.println("Longest Consecutive Run Length: " + maxCount);
    }
}