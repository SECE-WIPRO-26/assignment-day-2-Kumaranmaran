//Check if a Number is Odd
import java.util.*;
public class Program2 {
    public static int isOdd(int num) {
        if (num % 2 != 0)  
            return 2;       
        else
            return 1;       
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int input = sc.nextInt();

        int result = isOdd(input);

        if (result == 2)
            System.out.println("The number is Odd.");
        else
            System.out.println("The number is Even.");
    }
}
