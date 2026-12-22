import java.util.*;

public class P3_Inventory_Shelf_Zero_Stock_Gaps_Compacted_Left {
    public static void main(String[] args) {
        ArrayList<Integer> rows = new ArrayList<>(Arrays.asList(0, 14, 0, 28, 9, 35));

        int write = 0;

        for(int curr = 0; curr < rows.size(); curr++) {
            if(rows.get(curr) != 0) {
                Collections.swap(rows, write, curr);
                write++;
            }
        }
        System.out.println(rows);
    }
}
