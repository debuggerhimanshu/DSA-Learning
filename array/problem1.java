package array;
import java.util.*;

/* 
We have to return an array of length 2 in which the first element will be the Kth smallest and the second element will be the Kth largest element in the Array.
*/
public class problem1 {
    static int [] returnArray(int arr[],int x){
        Arrays.sort(arr);
        int ans[] = {arr[x-1], arr[arr.length-x]};

        return ans;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

       int result [] = returnArray(arr, 2);
       System.out.println(Arrays.toString(result));
    }
}
