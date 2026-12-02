package Day1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your lucky number");
        int num = sc.nextInt();
        System.out.println("Youe lucky number is : "+ num);

        System.out.print("Enter your name: ");

        String name = sc.nextLine();
        System.out.println("Your name is: "+ name);
    }
    
}
