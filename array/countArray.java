package array;

public class countArray {

    

    static int countArray(int arr[], int target){
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target){
                count++;
            }
        }

        return count;

    }

    static int lastOccurence(int arr [], int x){
        int lastIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==x) {
                lastIndex = i;
                
            }
            
        }
        if (lastIndex == -1) {
            System.out.println("No such Index in the array");
        }
        return lastIndex;

    }
    public static void main(String[] args) {
        int arr [] = new int[5];
        arr[0] = 36;
        arr[1] = 44;
        arr[2] = 36;
        arr[3] = 72;
        arr[4] = 36;

        // int ans = countArray(arr, 36);
        // System.out.println(ans);
         System.out.println(lastOccurence(arr, 34));
        
        
    }
}
