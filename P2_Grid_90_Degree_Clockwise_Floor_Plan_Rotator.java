import java.util.Arrays;

public class P2_Grid_90_Degree_Clockwise_Floor_Plan_Rotator {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] transpose = new int[3][3];

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                transpose[j][i] = arr[i][j];
            }
        }
        reverse(transpose);

        for(int[] row : transpose) {
            System.out.println(Arrays.toString(row));
        }
    }
    public static void reverse(int[][] arr) {
        int temp;
        for(int i = 0; i < arr.length; i++) {
           for(int j = 0; j < arr[0].length/2 ; j++) {
               temp = arr[i][j];
               arr[i][j] = arr[i][arr[0].length - j - 1];
               arr[i][arr[0].length - j - 1] = temp;
            }
        }
    }
}
