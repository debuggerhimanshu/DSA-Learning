package array;
import java.util.*;

public class ReversingArray {
    static int [] reverseArray(int arr []){

        int ans [] = new int[arr.length];
        int j = 0;
        for (int i = arr.length-1; i >= 0; i--) {
            ans[j] = arr[i];
            j++;
        }
        return ans;
    }

    static void swap(int arr [], int i , int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    static int [] reverseWithout(int arr[]){
        int i = 0; int j = arr.length-1;
        while (i<j){
            swap(arr, i, j);
            i++; j--;
        }
        return arr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Reverse of the array is : " + Arrays.toString(reverseWithout(arr)));
        
    }
}
