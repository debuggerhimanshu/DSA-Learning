package Day2;
import java.util.*;

public class SumOfDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");

        int num = sc.nextInt();
        int digit=0;
        int sum = 0;
        while (num>0) {
            digit = num%10;
            num = num/10;
            sum += digit;
            
            
        }
        System.out.println("The sum of the digits are : "+sum);
    }
}
