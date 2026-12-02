package Day2;
import java.util.*;

public class Reverese {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int num = sc.nextInt();

        int digit = 0;
        int reverse = 0;
        while (num>0) {
            digit = num%10;
            reverse = reverse*10+digit;
            num = num/10;

            
            
        }
        System.out.println("The reveres of the number is : "+ reverse);

        

       
    }
}
