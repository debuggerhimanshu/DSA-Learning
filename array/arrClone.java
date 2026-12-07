package array;

public class arrClone {
    static void printArr(int [] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }
    }

    public static void main(String[] args) {
        int arr [] = new int[5];
        arr[0] = 90;
        arr[1] = 20;
        arr[2] = 40;
        arr[3] = 10;

        printArr(arr);
        int arr_2[] = arr;

        System.out.println(" ");

        arr_2[0] = 64;
        arr_2[1] = 24;
        arr_2[2] = 14;


        printArr(arr_2);
        System.out.println(" ");

        int arr_3[] = arr.clone();

        arr_3[0] = 23;
        arr_3[2] = 223;
        arr_3[3] = 3;

        printArr(arr_3);

        
    }
}
