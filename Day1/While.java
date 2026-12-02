package Day1;
import java.util.*;

public class While {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");

        int num = sc.nextInt();
        int n = 1;

        int sum = 0;
        
        while (n<num+1) {
            sum += n;
            n++;
            
        }

        System.out.println("Ther sum of the numbers are : "+sum);

    }
    
}
