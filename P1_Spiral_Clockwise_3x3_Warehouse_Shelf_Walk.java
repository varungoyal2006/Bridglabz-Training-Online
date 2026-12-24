public class P1_Spiral_Clockwise_3x3_Warehouse_Shelf_Walk {
    public static void main(String[] args) {
        int arr[][] = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int i1 = 0, i2 = 2, j1 = 0, j2 = 2;

        while(i1 <= i2 && j1 <= j2) {
            for (int i = j1; i <= j2; i++) {
                System.out.println(arr[i1][i]);
            }
            i1++;

            for (int i = i1; i <= i2; i++) {
                System.out.println(arr[i][j2]);
            }
            j2--;

            for (int i = j2; i >= j1; i--) {
                System.out.println(arr[i2][i]);
            }
            i2--;

            for (int i = i2; i >= i1; i--) {
                System.out.println(arr[i][j1]);
            }
            j1++;
        }
    }
}
