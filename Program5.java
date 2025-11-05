//Sum of Last Digits of Two Numbers
import java.util.*;
public class Program5 {
     public static int addLastDigits(int num1, int num2) {
        num1 = Math.abs(num1);  
        num2 = Math.abs(num2);

        int lastDigit1 = num1 % 10;  
        int lastDigit2 = num2 % 10;  
        return lastDigit1 + lastDigit2;  
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int result = addLastDigits(num1, num2);
        System.out.println("Sum of last digits: " + result);
    }
}
