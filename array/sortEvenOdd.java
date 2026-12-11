package array;

import java.util.Arrays;
import java.util.Scanner;

public class sortEvenOdd {

    // swaping function
    static void swap(int arr[], int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
        return;
    }

    static int [] sortEven(int arr[]){
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2 == 0){
                swap(arr,idx,i);
                idx++;
            }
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
        
        System.out.println("Ans: "+ Arrays.toString(sortEven(arr)));
       
    }
}
