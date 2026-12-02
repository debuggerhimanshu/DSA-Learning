package Day1;
import java.util.Scanner;
public class SumOfTwoNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number 1: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the number 2: ");
        int num2 = sc.nextInt();

        System.out.print("Sum of the Two numbers are: "+ (num1+num2));
    }
    
}
