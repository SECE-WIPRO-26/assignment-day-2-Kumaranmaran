//Return Last Digit of a Number
import java.util.*;
public class Program3 {
    public static int lastDigit(int num) {
        num = Math.abs(num);   
        return num % 10;      
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int input = sc.nextInt();

        int result = lastDigit(input);
        System.out.println("Last digit: " + result);
    }
}
