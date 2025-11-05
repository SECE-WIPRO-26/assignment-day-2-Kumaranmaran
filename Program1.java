//Check if a Number is Even
import java.util.*;

public class Program1 {

    
    public static int isEven(int num) {
        if (num % 2 == 0)
            return 2;   
        else
            return 1;   
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int input = sc.nextInt();

        int result = isEven(input);

        if (result == 2)
            System.out.println("The number is Even.");
        else
            System.out.println("The number is Odd.");
    }
}
