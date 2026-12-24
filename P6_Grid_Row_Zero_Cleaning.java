import java.util.ArrayList;

public class P6_Grid_Row_Zero_Cleaning {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        ArrayList<ArrayList<Integer>> index = new ArrayList<>();
        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[0].length; j++) {
                if(arr[i][j] == 0) {
                    index.add(new ArrayList<>());
                    int n = index.size() - 1;
                    index.get(n).add(i);
                    index.get(n).add(j);
                }
            }
        }

        for(ArrayList<Integer> a : index) {
            int i = a.get(0);
            int j = a.get(1);
            makeZero(arr, i, j);
        }

        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }System.out.println();
        }

    }
    public static void makeZero(int[][] arr, int i, int j) {
        for(int t = 0; t < arr.length; t++) {
            arr[i][t] = 0;
        }
        for(int t = 0; t < arr.length; t++) {
            arr[t][j] = 0;
        }
    }
}
