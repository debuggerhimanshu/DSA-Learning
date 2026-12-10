package array;
import java.util.*;

public class rotateArray {
    static int [] rotateArray(int arr [], int k){
        int n = arr.length;
        k = k % n;
        int j = 0;
        int ans [] = new int [n];

        for (int i = n-k; i < n; i++) {
            ans[j] = arr[i];
            j++;
        }

        for (int i = 0; i < n-1; i++) {
            ans[j] = arr[i];
            j++;
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of Array: ");
        System.out.println();
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the rotation value: ");
        int k = sc.nextInt();
        System.out.println();
        int [] ans = rotateArray(arr, k);
        System.out.println("Rotation after "+k+" rotation : "+Arrays.toString(ans));
        
    }
}
