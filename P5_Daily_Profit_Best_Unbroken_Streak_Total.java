public class P5_Daily_Profit_Best_Unbroken_Streak_Total {
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};
        int current = arr[0];
        int max = arr[0];

        for(int i = 1; i < arr.length; i++) {
            current = Math.max(arr[i], current + arr[i]);
            max = Math.max(max, current);
        }
        System.out.println("Best Unbroken Streak Total: " + max);
    }
}
