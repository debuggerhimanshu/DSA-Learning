package Day1;
import java.util.*;

public class DivBy3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        boolean ans, ans1;

        ans = ((num%2 == 0)&& (num%3 == 0))? true: false;
        System.out.println(ans);

        ans1 = ((num%3 == 0) || (num%5 == 0))? true: false;
        System.out.println(ans1);

        
        
    }
    
}
