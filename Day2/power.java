package Day2;
import java.util.*;

public class power {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        int temp = a;

        System.out.print("Enter the Second number : ");
        int b = sc.nextInt();

        while(b>1){
            a = a*temp;
            b--;
        }
        System.out.println("The answer is : "+a);


    }
}
