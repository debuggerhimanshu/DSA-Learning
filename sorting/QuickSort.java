package sorting;
import java.util.*;

public class QuickSort {

    // Writing the method of partition
    static int partition(int arr[], int st, int end){

        int idx = st-1;
        for (int j = st; j < end; j++) {
            if(arr[j]<= arr[end]){
                idx++;
                int temp = arr[j];
                arr[j] = arr[idx];
                arr[idx] = temp;

            }
        }
        idx++;
        int temp = arr[end];
        arr[end] = arr[idx];
        arr[idx] = temp;

        return idx;


    }

    // Writing the method of quick sort

    static int[] quickSort(int arr [], int st, int end){
        if(st<end){ 
            int pIdx = partition(arr, st, end);
    
            quickSort(arr, st, pIdx-1);
            quickSort(arr, pIdx+1, end);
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

        System.out.println(Arrays.toString(quickSort(arr, 0, arr.length-1)));
        
    }
}
