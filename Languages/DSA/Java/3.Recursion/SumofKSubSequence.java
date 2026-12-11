import java.util.ArrayList;
import java.util.List;

public class SumofKSubSequence {
    public static void printKSubsequences(int index, List<Integer> ds, int s, int sum, int[] arr,int n) {
        if (index == n) {
            if (s == sum) {
                System.out.println(ds);
            }
            return;
        }
        // Pick the element
        ds.add(arr[index]);
        printKSubsequences(index + 1, ds, s + arr[index], sum, arr,n);
        ds.remove(ds.size() - 1);
        // Not pick the element
        printKSubsequences(index + 1, ds, s, sum, arr,n);
    }
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 1};
        int sum = 2;
        int n = arr.length;
        printKSubsequences(0, new ArrayList<>(), 0, sum, arr,n);
    }
}
