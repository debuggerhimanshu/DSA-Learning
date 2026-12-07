package array;
import java.util.*;

public class TargetSum {
    static int printSum(int arr [], int target){
        int n = arr.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                if (i+j == target){
                    ans++;
                }
                
            }
            
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");

        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            
        }

        System.out.println("Following is the array: ");
        for (int i : arr) {
            System.out.println(i+ " ");
        }

        int ans = printSum(arr, 7);
        System.out.println("The target sum is: "+ ans);
    }
}
