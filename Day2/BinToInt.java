package Day2;
import java.util.*;

public class BinToInt {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Binary number : ");
        int bin = sc.nextInt();

        //1001

        int ans = 0;
        int power = 1;

        while(bin>0){
            int digit = bin % 10;
            ans += digit*power;
            power *= 2;
            bin /= 10; 
        }
        System.out.println(ans);

    }
    
}
