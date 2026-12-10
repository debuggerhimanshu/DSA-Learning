/*
Example 1• Input: nums = [0, 1, 0, 3, 12]
• Output: [1, 3, 12, 0, 0]

Two-Pointer Technique. Keep one pointer to track the position where the next non-zero element should go, and use a loop variable to scan through the array.
*/

package array;
import java.util.*;

public class arrayManipulation {

    static int [] shiftZeros(int [] arr){
        int i =0;
        int j = arr.length-1;

        while (i <j){
            if ( arr[i] == 0){
                int pic = arr[i];
                for(int k = i; k<j; k++){ //Shifting the array (Left shift)
                    arr[k] = arr[k+1];

                }
                arr[j] = pic;
                j --;


            }else{
                i++;
            }
        }
        return arr;

        
    }

    static int [] newShiftZero(int arr[]){
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]!= 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                j++;
            }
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

        System.out.println("The ans is : "+ Arrays.toString(newShiftZero(arr)));
        
    }
    
}
