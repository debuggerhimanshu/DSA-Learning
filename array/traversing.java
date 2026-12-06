package array;

public class traversing {
    public static void main(String[] args) {
        
        int num [] = {1,23,2,2,42,32,3,342,5,35};

        // usign for loop

        for(int i =0; i< num.length;i++){
            System.out.println(num[i]);
        }

        // using for each loop

        for (int i : num){
            System.out.println(i);
        }

        // using while loop

        int i =0;
        while (i<num.length) {
            System.out.println(num[i]);
            i++;
            
        }


    }
    
}
