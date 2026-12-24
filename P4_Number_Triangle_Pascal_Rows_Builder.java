import java.util.ArrayList;
import java.util.Scanner;

public class P4_Number_Triangle_Pascal_Rows_Builder {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> arrayList = new ArrayList<>();
        arrayList.add(new ArrayList<>());
        arrayList.add(new ArrayList<>());

        arrayList.get(0).add(1);
        arrayList.get(1).add(1);
        arrayList.get(1).add(1);

        System.out.println("Enter the number of rows: ");
         Scanner sc = new Scanner(System.in);

         int rows = sc.nextInt();

         int temp = 1;
         for(int i = 2; i < rows; i++) {
             arrayList.add(new ArrayList());
             arrayList.get(i).add(1);
             for(int col = 1; col <= temp; col++) {
                 int t = arrayList.get(i - 1).get(col - 1) + arrayList.get(i - 1).get(col);
                 arrayList.get(i).add(t);
             }
             temp++;
             arrayList.get(i).add(1);
         }

         for(ArrayList<Integer> row : arrayList) {
             for(int i : row) {
                 System.out.print(i + " ");
             }
             System.out.println();
         }
    }
}
