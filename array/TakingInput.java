package array;
import java.util.*;


public class TakingInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the size of Array: ");
        int n = sc.nextInt();
        int [] arr = new int [n];

        System.out.print("Enter" + n +" elements of array");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }

    }
    
}
