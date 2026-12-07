package array;
import java.util.*;

public class secondSmallest {
    static int secSmall(int arr[]){

        int min = Integer.MAX_VALUE;
        int secMin = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min){
                min = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == min){
                arr[i] = Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]< secMin){
                secMin = arr[i];
            }
        }
        return secMin;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The second smallest value is : "+ secSmall(arr));
        
    }
}
