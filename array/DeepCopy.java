package array;

public class DeepCopy {
    static void printArr(int [] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }
    }
    public static void main(String[] args) {
        int arr []= new int [5];
        arr[0]= 1;
        arr[1]= 01;
        arr[2]= 19;
        arr[3]= 15;
        arr[4]= 51;

        
        int arr_2 [] = arr.clone();
        arr_2[0] = 98;
        arr_2[1] = 22;
        
        printArr(arr);
        System.out.println(" ");
        printArr(arr_2);

        System.out.println(arr);
        System.out.println(arr_2);



    }
}
