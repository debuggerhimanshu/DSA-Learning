package array;
import java.util.*;

public class maxSubarrySum {
    static int maxSubarraySum(int arr[]){

        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int currSum = 1;
            for (int j = 0; j < arr.length; j++) {
                currSum += arr[j];
                maxSum = Math.max(currSum, maxSum);
            }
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

        int ans = maxSubarraySum(arr);
        System.out.println(ans);
        
    }
}
