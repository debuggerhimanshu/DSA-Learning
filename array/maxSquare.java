package array;

import java.util.Arrays;
import java.util.Scanner;

public class maxSquare {

    // swaping function
    static void swap(int arr[], int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
        return;
    }

    // reversing an array;
    static int [] reverse(int arr[]){
        int i =0; int j = arr.length-1;
        while(i<=j){
            swap(arr, i, j);
            i++; j--;
        }
        return arr;
    }

    // Main logic of the program
    static int [] maxSquareArray(int arr[]){
        int i = 0; 
        int j = arr.length-1;
        int k =0;
        int ans [] = new int[arr.length];

        while (i<=j) {
          if(Math.abs(arr[i])>Math.abs(arr[j])){
            ans[k] = arr[i]*arr[i];
            k++;
            i++;
          }else{
            ans[k] = arr[j]*arr[j];
            k++;
            j--;
          }
        }
        reverse(ans);
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.println("Ans: "+ Arrays.toString(maxSquareArray(arr)));
       
    }
}
