import java.util.List;
import java.util.ArrayList;

public class AllSubSequence {

   public static void printSubsequences(int index, List<Integer> list, int [] arr, int n) {
     if (index == n) {
        for (int it : list) {
            System.out.print(it + " ");
        }

        if (list.size() == 0) {
            System.out.print("{}");
        }
        System.out.println();
        return;
     }

     printSubsequences(index + 1, list, arr, n);
     list.add(arr[index]);
     printSubsequences(index + 1, list, arr, n);
     list.remove(list.size() - 1);
   }
    public static void main(String[] args) {
        int n = 3;
        int arr[] = {3, 1, 2};
        printSubsequences(0, new ArrayList<>(), arr, n);
    }
}