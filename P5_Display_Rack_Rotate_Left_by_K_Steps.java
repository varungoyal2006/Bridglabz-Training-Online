public class P5_Display_Rack_Rotate_Left_by_K_Steps {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        int rotateBy = 2;

        reverseBy(arr, 0, 1);
        reverseBy(arr, rotateBy, 5);
        reverseBy(arr, 0, 5);

        for(int i = 0; i <= 5; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    public static void reverseBy(int[] arr, int start, int end) {
        while(start < end) {
            int temp = arr[start];
            arr[start++] = arr[end];
            arr[end--] = temp;
        }
    }
}
