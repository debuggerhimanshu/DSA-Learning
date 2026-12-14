package array;
import java.util.*;

public class maxEquilibrium {
    static int maxEquSum(int arr[]){
        int totalSum = 0;
        int leftSum = 0;

        for (int i : arr) {
            totalSum += i;
        }

        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int rightSum = totalSum - leftSum - arr[i];

            if(leftSum == rightSum){
                maxSum = Math.max(maxSum, rightSum);
            }

            leftSum += arr[i];
        }

        if (maxSum == Integer.MIN_VALUE){
            maxSum = -1;
        }

        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int ans = maxEquSum(arr);
        System.out.println(ans);
        
    }
}
