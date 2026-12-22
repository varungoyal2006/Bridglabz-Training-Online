public class P4_Two_Way_Square_Grid_Diagonal_Sum_Checker {
    public static void main(String[] args) {
        int[][] arr = {{10, 20, 30}, {40, 50, 60}, {70, 80, 90}};
        int firstDiagonal = 0;
        for (int i = 0; i < 3; i++) {
            firstDiagonal += arr[i][i];
        }
        int secondDiagonal = 0;
        int j = 2;
        for (int i = 0; i < 3; i++) {
            secondDiagonal += arr[i][j--];
        }
        System.out.println("Primary Diagonal: " + firstDiagonal);
        System.out.println("Secondary Diagonal: " + secondDiagonal);
    }
}
