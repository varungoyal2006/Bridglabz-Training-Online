public class P3_Terrain_Map_Saddle_Point_lookout_Spotter {
    public static void main(String[] args) {
        int[][] arr = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                if(check(arr, i, j) == true) {
                    System.out.println("Saddle Point: " + arr[i][j] + " at Row: " + (i + 1) + " Column: " + (j + 1));
                }
            }
        }
    }
    public static boolean check(int[][] arr, int i, int j) {
        int curr = arr[i][j];
        for(int i1 = 0; i1 < arr.length; i1++) {
            if(curr > arr[i][i1]) {
                return false;
            }
        }
        for(int i1 = 0; i1 < arr.length; i1++) {
            if(curr < arr[i1][j]) {
                return false;
            }
        }

        return true;
    }
}
