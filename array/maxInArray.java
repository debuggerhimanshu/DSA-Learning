package array;



public class maxInArray {
    public static void main(String[] args) {
        int arr [] = {1,2,32,42,4,5,5,5,6,3,52,5,2};
        
        int ans = 0;

        for (int i : arr){
            if(i>ans){
                ans = i;
            }

        }

        System.out.println("Maximum num is : " + ans);
    }
}
