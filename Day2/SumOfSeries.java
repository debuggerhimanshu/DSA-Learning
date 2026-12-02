package Day2;
import java.util.*;
public class SumOfSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number till to find the sum : ");
        int num = sc.nextInt();
        int evenSum = 0;
        int oddSum = 0;


        for (int i = 1; i <= num; i++) {
            if(i%2==0){
                evenSum = evenSum+i;
            }else{
                oddSum = oddSum+i;
            }
            
        }
        int actualSum = oddSum - evenSum;

        System.out.println("The sum of the series is : "+ actualSum);
    }
}
