package Day2;
import java.util.*;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int num = sc.nextInt();
        int digit = 0;
        int count = 0;

        while (num > 0) {
            digit = num/10;
            num = digit;
            count++;
            
        }
        System.out.println("The count of the number is : "+count);

    }
}