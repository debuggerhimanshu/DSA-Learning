package array;
import java.util.*;

public class sortingArray01 {

    // swaping function
    static void swap(int arr[], int a, int b){
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
        return;
    }

    // two pointers approach

    static int [] sortVersion2(int arr []){
        int i = 0;
        int j = arr.length-1;

        while(i<j){
            if (arr[i]==0){
                i++;
            }else if (arr[j]== 1) {
                j--;
                
            }else{
                swap(arr, i, j);
                i++; j--;
            }
        }
        return arr;
    }

    static int [] sort01(int arr[]){
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==0){
                count++;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 1;
        }
        for (int i = 0; i < count; i++) {
            arr[i] = 0;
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
        
        System.out.println("Ans: "+ Arrays.toString(sortVersion2(arr)));
       
    }
}
