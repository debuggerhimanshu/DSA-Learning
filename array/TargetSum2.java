package array;

import java.util.Scanner;

public class TargetSum2 {
    static int printSum(int arr [], int target){
        int n = arr.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                for (int j2 = j+1; j2 < arr.length; j2++) {
                    if (arr[i]+arr[j]+arr[j2] == target){
                    ans++;
                }
                    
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
        System.out.println("Enter the "+n+" elements of the array.");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            
        }

        System.out.println("Following is the array: ");
        for (int i : arr) {
            System.out.println(i+ " ");
        }

        int ans = printSum(arr, 12);
        System.out.println("The target sum is: "+ ans);
    }
}
