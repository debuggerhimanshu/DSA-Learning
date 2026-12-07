package array;

public class isSorted {
    static boolean checkSorted(int arr []){
        boolean check = true;

        for (int i = 1; i < arr.length; i++) {
            if(arr[i]<arr[i-1]){
                check = false;
                break;
            }
            
        }
        return check;

        
    }

    public static void main(String[] args) {
        int arr [] = new int[5];
        arr[0] = 36;
        arr[1] = 44;
        arr[2] = 46;
        arr[3] = 72;
        arr[4] = 86;

        System.out.println(checkSorted(arr));
    }
    
}
