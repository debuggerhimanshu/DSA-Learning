package array;
import java.util.*;

public class SecondMax {
    static int secondMaxArr(int arr[]){
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                max = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]== max){
                arr[i] = Integer.MIN_VALUE;
            }
            
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>secondMax){
                secondMax = arr[i];
            }
        }
        return secondMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The second maximum number is: "+ secondMaxArr(arr));
        
    }
}
