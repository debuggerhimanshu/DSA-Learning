package Day1;
import java.util.*;

public class StremOfNums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int sum = 0;

        while(num!=-1){
            sum += num;
            num= sc.nextInt();
        }
        System.out.println(sum);

        for (int i = 0; i<= num;i++){
            sum += i;
            num=sc.nextInt();
        }
    }
    
}
