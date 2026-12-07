package array;

import java.util.Scanner;

public class unique {

    static int uniqueNum(int arr []){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]){
                    arr[i]= -1;
                    arr[j]= -1;

                }
                
                
            }
        }
        int ans = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>0){
                ans = arr[i];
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

        System.out.println("The unique number is : "+uniqueNum(arr));
    }
}

