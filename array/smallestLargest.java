package array;

public class smallestLargest {

    static int [] smLar(int arr[]){
        int ans[] =new int[2];
        int small = arr[0];
        int large = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]<small){
                small = arr[i];
            }
            if (arr[i]>large) {
                large = arr[i];
                
            }
            
        }

        ans[0] = small;
        ans[1] = large;

        for (int i : ans) {
            System.out.print(i+ " ");
            
        }
        return ans;
    }

    public static void main(String[] args) {
        int arr [] = new int[5];
        arr[0] = 36;
        arr[1] = 44;
        arr[2] = 46;
        arr[3] = 72;
        arr[4] = 86;


        System.out.println(smLar(arr));
    }
    
}
