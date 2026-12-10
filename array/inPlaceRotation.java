package array;
import java.util.*;

public class inPlaceRotation {
    static void reverseArray(int [] arr, int i, int j){
        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            i++;
            j--;
            
        }
    }

    static int [] rotateInPlace(int [] arr, int k){
        int n = arr.length;
        k = k%n;
        reverseArray(arr, n-k, n);
        reverseArray(arr, 0, n-k-1);
        reverseArray(arr, 0, n);

        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = sc.nextInt();
        System.out.println("Enter the rotation : ");
        int k = sc.nextInt();
        System.out.println("Enter the Arrays input: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int [] ans = rotateInPlace(arr, k);
        
    }
}
